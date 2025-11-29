package com.rpgeuphoriaapi.rest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rpgeuphoriaapi.model.domain.dto.JwtResponseDTO;
import com.rpgeuphoriaapi.model.domain.dto.UsuarioAutenticacaoDTO;
import com.rpgeuphoriaapi.model.util.JwtUtil;
import com.rpgeuphoriaapi.rest.api.ApiResponse;
import com.rpgeuphoriaapi.rest.api.EncryptedRequest;
import com.rpgeuphoriaapi.rest.api.EncryptedResponse;
import com.rpgeuphoriaapi.rest.config.service.EncryptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "API para autenticação de usuários")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final EncryptionService encryptionService;
    private final ObjectMapper objectMapper;

    @PostMapping("/login")
    @Operation(
            summary = "Login",
            description = "Recebe credenciais criptografadas e retorna JWT criptografado"
    )
    public ResponseEntity<EncryptedResponse> login(
            @RequestBody EncryptedRequest encryptedRequest,
            HttpServletResponse httpResponse
    ) {
        UsuarioAutenticacaoDTO authRequest = null;

        try {
            authRequest = decryptRequest(encryptedRequest);

            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    );

            Authentication authentication = authenticationManager.authenticate(authenticationToken);

            if (authentication.isAuthenticated()) {
                String token = jwtUtil.generateToken(authRequest.getUsername());
                String nomeUsuario = authRequest.getUsername();

                JwtResponseDTO dto = jwtUtil.retornaResponse(token, nomeUsuario);

                ApiResponse<JwtResponseDTO> response =
                        ApiResponse.success(dto, "Autenticação realizada com sucesso");

                return createEncryptedResponse(response, HttpStatus.OK);
            } else {
                return createErrorResponse("Usuário ou senha inválidos", HttpStatus.UNAUTHORIZED);
            }

        } catch (AuthenticationException e) {
            log.warn("Falha de autenticação para usuário {}: {}",
                    authRequest != null ? authRequest.getUsername() : "desconhecido",
                    e.getMessage());
            return createErrorResponse("Usuário ou senha inválidos", HttpStatus.UNAUTHORIZED);

        } catch (Exception e) {
            log.error("Erro interno ao autenticar usuário {}: {}",
                    authRequest != null ? authRequest.getUsername() : "desconhecido",
                    e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    private <T> UsuarioAutenticacaoDTO decryptRequest(EncryptedRequest encryptedRequest) throws Exception {
        String decrypted = encryptionService.decryptFromJson(encryptedRequest.data(), encryptedRequest.iv());
        return objectMapper.readValue(decrypted, UsuarioAutenticacaoDTO.class);
    }

    private ResponseEntity<EncryptedResponse> createEncryptedResponse(ApiResponse<?> response, HttpStatus status) {
        try {
            String json = objectMapper.writeValueAsString(response);
            String encrypted = encryptionService.encrypt(json);
            String[] parts = encrypted.split(":");

            return ResponseEntity.status(status)
                    .body(new EncryptedResponse(
                            parts[0],
                            parts[1],
                            LocalDateTime.now().toString()
                    ));

        } catch (Exception e) {
            log.error("Erro crítico ao criptografar response: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private ResponseEntity<EncryptedResponse> createErrorResponse(String message, HttpStatus status) {
        ApiResponse<Object> error = ApiResponse.error(message, status.value());
        return createEncryptedResponse(error, status);
    }
}
