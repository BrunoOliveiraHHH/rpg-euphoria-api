package com.rpgeuphoriaapi.model.util;

import com.rpgeuphoriaapi.model.domain.dto.JwtResponseDTO;
import com.rpgeuphoriaapi.model.domain.dto.UsuarioDTO;
import com.rpgeuphoriaapi.model.service.UsuarioService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtUtil {

    private static final long EXPIRATION_TIME = 86400000;

    @Value("${security.jwt.secret}")
    private String SECRET;

    private SecretKey SECRET_KEY;

    private final UsuarioService usuarioService;

    // ----------------------------------------------------------
    // LAZY SECRET KEY INITIALIZATION
    // ----------------------------------------------------------
    private SecretKey getKey() {
        if (SECRET_KEY == null) {
            byte[] decodedKey = Base64.getDecoder().decode(SECRET);
            SECRET_KEY = Keys.hmacShaKeyFor(decodedKey);
        }
        return SECRET_KEY;
    }

    // ----------------------------------------------------------
    // TOKEN GENERATION
    // ----------------------------------------------------------
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getKey())
                .compact();
    }

    // ----------------------------------------------------------
    // VALIDATION
    // ----------------------------------------------------------
    public boolean isTokenValid(String token, String username) {
        String extracted = extractUsername(token);
        return extracted.equals(username) && !isTokenExpired(token);
    }

    public boolean isTokenValid(String token) {
        try {
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // ----------------------------------------------------------
    // EXTRACT DATA
    // ----------------------------------------------------------
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // ----------------------------------------------------------
    // RESPONSE BUILDERS
    // ----------------------------------------------------------
    public JwtResponseDTO retornaResponse(String token, String nomeUsuario) {
        UsuarioDTO usuario = usuarioService.findByNome(nomeUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return new JwtResponseDTO(
                nomeUsuario,
                token,
                usuario.email(),
                usuario.id()
        );
    }

    public JwtResponseDTO retornaResponseFromToken(String token) {
        return retornaResponse(token, extractUsername(token));
    }
}
