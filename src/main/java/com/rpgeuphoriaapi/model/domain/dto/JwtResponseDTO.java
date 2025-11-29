package com.rpgeuphoriaapi.model.domain.dto;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class JwtResponseDTO {
    private String nome;
    private String token;
    private String email;
    private Long usuarioid;
}
