package com.rpgeuphoriaapi.rest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rpgeuphoriaapi.model.domain.dto.UsuarioDTO;
import com.rpgeuphoriaapi.model.domain.filter.UsuarioFilter;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import com.rpgeuphoriaapi.model.service.UsuarioService;
import com.rpgeuphoriaapi.rest.api.ApiResponse;
import com.rpgeuphoriaapi.rest.api.EncryptedRequest;
import com.rpgeuphoriaapi.rest.api.EncryptedResponse;
import com.rpgeuphoriaapi.rest.config.service.EncryptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuários", description = "API para gerenciamento de usuários do sistema")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final EncryptionService encryptionService;
    private final ObjectMapper objectMapper;

    // ========== ENDPOINTS CRIPTOGRAFADOS TRANSPARENTES ==========

    @GetMapping
    @Operation(summary = "Listar todos os usuários", description = "Retorna lista criptografada de usuários")
    public ResponseEntity<EncryptedResponse> findAll() {
        try {
            List<UsuarioDTO> usuarios = usuarioService.findAll();
            ApiResponse<List<UsuarioDTO>> response = ApiResponse.success(usuarios);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro ao listar usuários: {}", e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID", description = "Retorna usuário criptografado por ID")
    public ResponseEntity<EncryptedResponse> findById(@PathVariable Long id) {
        try {
            return usuarioService.findById(id)
                    .map(usuarioDTO -> {
                        ApiResponse<UsuarioDTO> response = ApiResponse.success(usuarioDTO);
                        return createEncryptedResponse(response, HttpStatus.OK);
                    })
                    .orElse(createErrorResponse("Usuário não encontrado", HttpStatus.NOT_FOUND));

        } catch (Exception e) {
            log.error("Erro ao buscar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    @Operation(summary = "Criar novo usuário", description = "Cria usuário com dados criptografados")
    public ResponseEntity<EncryptedResponse> create(@RequestBody EncryptedRequest encryptedRequest) {
        try {
            // Descriptografar e validar request
            UsuarioDTO usuarioDTO = decryptRequest(encryptedRequest, UsuarioDTO.class);

            // Processar criação
            UsuarioDTO createdUsuario = usuarioService.save(usuarioDTO);
            ApiResponse<UsuarioDTO> response = ApiResponse.created(createdUsuario);

            return createEncryptedResponse(response, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            log.error("Erro de negócio ao criar usuário: {}", e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao criar usuário: {}", e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar usuário", description = "Atualiza usuário com dados criptografados")
    public ResponseEntity<EncryptedResponse> update(
            @PathVariable Long id,
            @RequestBody EncryptedRequest encryptedRequest) {
        try {
            // Descriptografar request
            UsuarioDTO usuarioDTO = decryptRequest(encryptedRequest, UsuarioDTO.class);

            // Garantir que o ID do path é usado
            UsuarioDTO updateDTO = new UsuarioDTO(
                    id, usuarioDTO.nome(), usuarioDTO.email(), usuarioDTO.senha(),
                    usuarioDTO.nomeExibicao(), usuarioDTO.statusOnline(), usuarioDTO.tipoUsuario(),
                    usuarioDTO.servidorConectado(), usuarioDTO.ativo(), usuarioDTO.dataCadastro(),
                    usuarioDTO.notificacoesAtivas()
            );

            // Processar atualização
            UsuarioDTO updatedUsuario = usuarioService.update(updateDTO);
            ApiResponse<UsuarioDTO> response = ApiResponse.success(updatedUsuario, "Usuário atualizado com sucesso");

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            log.error("Erro de negócio ao atualizar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao atualizar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir usuário", description = "Exclui usuário por ID")
    public ResponseEntity<EncryptedResponse> delete(@PathVariable Long id) {
        try {
            usuarioService.delete(id);
            ApiResponse<String> response = ApiResponse.success("Usuário excluído com sucesso");

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            log.error("Erro ao excluir usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao excluir usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar usuários com filtro", description = "Busca criptografada com filtros")
    public ResponseEntity<EncryptedResponse> search(
            @RequestParam(required = false) String filterData,
            @RequestParam(required = false) String filterIv,
            @PageableDefault(size = 20, sort = "nome") Pageable pageable) {

        try {
            UsuarioFilter filter = null;

            // Se veio filtro criptografado, descriptografa
            if (filterData != null && filterIv != null) {
                String decryptedFilter = encryptionService.decryptFromJson(filterData, filterIv);
                filter = objectMapper.readValue(decryptedFilter, UsuarioFilter.class);
            }

            Page<UsuarioDTO> usuarios = usuarioService.search(filter, pageable);
            ApiResponse<Page<UsuarioDTO>> response = ApiResponse.success(usuarios);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro na busca de usuários: {}", e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/status/{statusOnline}")
    @Operation(summary = "Listar por status online", description = "Lista usuários por status online")
    public ResponseEntity<EncryptedResponse> findByStatusOnline(@PathVariable StatusOnline statusOnline) {
        try {
            List<UsuarioDTO> usuarios = usuarioService.findByStatusOnline(statusOnline);
            ApiResponse<List<UsuarioDTO>> response = ApiResponse.success(usuarios);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro ao buscar por status {}: {}", statusOnline, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/tipo/{tipoUsuario}")
    @Operation(summary = "Listar por tipo", description = "Lista usuários por tipo")
    public ResponseEntity<EncryptedResponse> findByTipoUsuario(@PathVariable TipoUsuario tipoUsuario) {
        try {
            List<UsuarioDTO> usuarios = usuarioService.findByTipoUsuario(tipoUsuario);
            ApiResponse<List<UsuarioDTO>> response = ApiResponse.success(usuarios);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro ao buscar por tipo {}: {}", tipoUsuario, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("/{id}/senha")
    @Operation(summary = "Atualizar senha", description = "Atualiza senha com dados criptografados")
    public ResponseEntity<EncryptedResponse> updatePassword(
            @PathVariable Long id,
            @RequestBody EncryptedRequest encryptedRequest) {
        try {
            // Descriptografar nova senha
            String novaSenha = decryptRequest(encryptedRequest, String.class);

            // Processar atualização
            usuarioService.updatePassword(id, novaSenha);
            ApiResponse<String> response = ApiResponse.success("Senha atualizada com sucesso");

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            log.error("Erro ao atualizar senha do usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao atualizar senha do usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{id}/ativar")
    @Operation(summary = "Ativar usuário", description = "Ativa usuário no sistema")
    public ResponseEntity<EncryptedResponse> activateUser(@PathVariable Long id) {
        try {
            UsuarioDTO usuarioAtivado = usuarioService.activateUser(id);
            ApiResponse<UsuarioDTO> response = ApiResponse.success(usuarioAtivado, "Usuário ativado com sucesso");

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            log.error("Erro ao ativar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao ativar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{id}/desativar")
    @Operation(summary = "Desativar usuário", description = "Desativa usuário no sistema")
    public ResponseEntity<EncryptedResponse> deactivateUser(@PathVariable Long id) {
        try {
            UsuarioDTO usuarioDesativado = usuarioService.deactivateUser(id);
            ApiResponse<UsuarioDTO> response = ApiResponse.success(usuarioDesativado, "Usuário desativado com sucesso");

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            log.error("Erro ao desativar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Erro interno ao desativar usuário ID {}: {}", id, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/verificar/nome/{nome}")
    @Operation(summary = "Verificar nome disponível", description = "Verifica se nome está disponível")
    public ResponseEntity<EncryptedResponse> isNomeAvailable(@PathVariable String nome) {
        try {
            boolean disponivel = !usuarioService.existsByNome(nome);
            ApiResponse<Boolean> response = ApiResponse.success(disponivel);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro ao verificar nome {}: {}", nome, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/verificar/email/{email}")
    @Operation(summary = "Verificar email disponível", description = "Verifica se email está disponível")
    public ResponseEntity<EncryptedResponse> isEmailAvailable(@PathVariable String email) {
        try {
            boolean disponivel = !usuarioService.existsByEmail(email);
            ApiResponse<Boolean> response = ApiResponse.success(disponivel);

            return createEncryptedResponse(response, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Erro ao verificar email {}: {}", email, e.getMessage());
            return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== MÉTODOS AUXILIARES ==========

    private <T> T decryptRequest(EncryptedRequest encryptedRequest, Class<T> valueType) throws Exception {
        String decryptedData = encryptionService.decryptFromJson(encryptedRequest.data(), encryptedRequest.iv());
        return objectMapper.readValue(decryptedData, valueType);
    }

    private ResponseEntity<EncryptedResponse> createEncryptedResponse(ApiResponse<?> response, HttpStatus status) {
        try {
            String responseJson = objectMapper.writeValueAsString(response);
            String encryptedResponse = encryptionService.encrypt(responseJson);
            String[] parts = encryptedResponse.split(":");

            return ResponseEntity.status(status)
                    .body(new EncryptedResponse(parts[0], parts[1], LocalDateTime.now().toString()));

        } catch (Exception e) {
            log.error("Erro crítico ao criptografar response: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private ResponseEntity<EncryptedResponse> createErrorResponse(String message, HttpStatus status) {
        ApiResponse<Object> errorResponse = ApiResponse.error(message, status.value());
        return createEncryptedResponse(errorResponse, status);
    }
}
