package com.rpgeuphoriaapi.rest.api;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request criptografado")
public record EncryptedRequest(
        @Schema(description = "Dados criptografados em Base64") String data,
        @Schema(description = "IV (Initialization Vector) em Base64") String iv
) {
}
