package com.rpgeuphoriaapi.model.domain.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class UsuarioAutenticacaoDTO {
    private String username;
    private String password;
}