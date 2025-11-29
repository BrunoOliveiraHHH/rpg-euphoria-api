package com.rpgeuphoriaapi.rest.security;

import com.rpgeuphoriaapi.model.entity.Usuario;
import com.rpgeuphoriaapi.model.repository.UsuarioRepository;
import com.rpgeuphoriaapi.model.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@RequiredArgsConstructor
@Slf4j
public class JwtService {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;

    public String extractUsername(String token) {
        try {
            return extractAllClaims(token).getSubject();
        } catch (JwtException e) {
            log.warn("Token inválido ao extrair usuário: {}", e.getMessage());
            return null;
        }
    }

    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            Date expiration = claims.getExpiration();
            return expiration == null || !expiration.after(new Date());
        } catch (ExpiredJwtException e) {
            log.info("Token expirado: {}", e.getMessage());
            return true;
        } catch (JwtException e) {
            log.warn("Falha ao validar token: {}", e.getMessage());
            return true;
        }
    }

    private Claims extractAllClaims(String token) {
        return jwtUtil.extractAllClaims(token);
    }

    @Transactional(readOnly = true)
    public UserDetail validateTokenAndGetUser(String token) {
        if (token == null || token.isBlank()) {
            log.debug("Token ausente ou vazio");
            return null;
        }

        if (isTokenValid(token)) {
            log.debug("Token inválido ou expirado");
            return null;
        }

        String username = extractUsername(token);
        if (username == null) {
            return null;
        }

        Usuario usuario = usuarioRepository.findByNome(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return new UserDetail(usuario);
    }
}
