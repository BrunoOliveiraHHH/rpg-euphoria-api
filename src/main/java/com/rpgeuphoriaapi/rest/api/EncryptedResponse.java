package com.rpgeuphoriaapi.rest.api;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response criptografado")
public record EncryptedResponse(
        @Schema(description = "Dados criptografados em Base64") String data,
        @Schema(description = "IV (Initialization Vector) em Base64") String iv,
        @Schema(description = "Timestamp da resposta") String timestamp
) {
}