package com.rpgeuphoriaapi.rest.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
@Schema(description = "Resposta padrão da API")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        @Schema(description = "Timestamp da resposta") LocalDateTime timestamp,
        @Schema(description = "Status da operação") boolean success,
        @Schema(description = "Mensagem descritiva") String message,
        @Schema(description = "Código do status HTTP") int status,
        @Schema(description = "Dados retornados") T data,
        @Schema(description = "Detalhes do erro") String error
) {

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .success(true)
                .message("Operação realizada com sucesso")
                .status(200)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .success(true)
                .message(message)
                .status(200)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> created(T data) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .success(true)
                .message("Recurso criado com sucesso")
                .status(201)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, int status) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .success(false)
                .message(message)
                .status(status)
                .error("Erro na requisição")
                .build();
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .success(false)
                .message(message)
                .status(404)
                .error("Recurso não encontrado")
                .build();
    }
}
