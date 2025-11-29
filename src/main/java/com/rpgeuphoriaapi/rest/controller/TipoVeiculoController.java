package com.rpgeuphoriaapi.rest.controller;

    import com.fasterxml.jackson.databind.ObjectMapper;
    import com.rpgeuphoriaapi.model.domain.dto.TipoVeiculoDTO;
    import com.rpgeuphoriaapi.model.domain.filter.TipoVeiculoFilter;
    import com.rpgeuphoriaapi.model.service.TipoVeiculoService;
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
    @RequestMapping("/tipoVeiculos")
    @RequiredArgsConstructor
    @Tag(name = "TipoVeiculos", description = "API para gerenciamento de TipoVeiculos")
    public class TipoVeiculoController {

        private final TipoVeiculoService tipoVeiculoService;
        private final EncryptionService encryptionService;
        private final ObjectMapper objectMapper;

        @GetMapping
        @Operation(summary = "Listar todos", description = "Retorna lista criptografada")
        public ResponseEntity<EncryptedResponse> findAll() {
            try {
                List<TipoVeiculoDTO> list = tipoVeiculoService.findAll();
                ApiResponse<List<TipoVeiculoDTO>> response = ApiResponse.success(list);
                return createEncryptedResponse(response, HttpStatus.OK);
            } catch (Exception e) {
                log.error("Erro ao listar tipoVeiculos: {}", e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @GetMapping("/{id}")
        @Operation(summary = "Buscar por ID", description = "Retorna criptografado")
        public ResponseEntity<EncryptedResponse> findById(@PathVariable Long id) {
            try {
                return tipoVeiculoService.findById(id)
                        .map(dto -> createEncryptedResponse(ApiResponse.success(dto), HttpStatus.OK))
                        .orElse(createErrorResponse("TipoVeiculo não encontrado", HttpStatus.NOT_FOUND));
            } catch (Exception e) {
                log.error("Erro ao buscar TipoVeiculo ID {}: {}", id, e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @PostMapping
        @Operation(summary = "Criar novo", description = "Cria com dados criptografados")
        public ResponseEntity<EncryptedResponse> create(@RequestBody EncryptedRequest encryptedRequest) {
            try {
                TipoVeiculoDTO dto = decryptRequest(encryptedRequest, TipoVeiculoDTO.class);
                TipoVeiculoDTO created = tipoVeiculoService.create(dto);
                ApiResponse<TipoVeiculoDTO> response = ApiResponse.created(created);
                return createEncryptedResponse(response, HttpStatus.CREATED);
            } catch (RuntimeException e) {
                log.error("Erro de negócio ao criar TipoVeiculo: {}", e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao criar TipoVeiculo: {}", e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @PutMapping("/{id}")
        @Operation(summary = "Atualizar", description = "Atualiza com dados criptografados")
        public ResponseEntity<EncryptedResponse> update(
                @PathVariable Long id,
                @RequestBody EncryptedRequest encryptedRequest) {
            try {
                TipoVeiculoDTO dto = decryptRequest(encryptedRequest, TipoVeiculoDTO.class);

                TipoVeiculoDTO updated = tipoVeiculoService.update(id, dto);
                ApiResponse<TipoVeiculoDTO> response = ApiResponse.success(updated, "TipoVeiculo atualizado com sucesso");
                return createEncryptedResponse(response, HttpStatus.OK);

            } catch (RuntimeException e) {
                log.error("Erro de negócio ao atualizar TipoVeiculo ID {}: {}", id, e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao atualizar TipoVeiculo ID {}: {}", id, e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @DeleteMapping("/{id}")
        @Operation(summary = "Excluir", description = "Exclui por ID")
        public ResponseEntity<EncryptedResponse> delete(@PathVariable Long id) {
            try {
                tipoVeiculoService.delete(id);
                ApiResponse<String> response = ApiResponse.success("TipoVeiculo excluído com sucesso");
                return createEncryptedResponse(response, HttpStatus.OK);
            } catch (RuntimeException e) {
                log.error("Erro ao excluir TipoVeiculo ID {}: {}", id, e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao excluir TipoVeiculo ID {}: {}", id, e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @GetMapping("/search")
        @Operation(summary = "Buscar com filtro", description = "Busca criptografada")
        public ResponseEntity<EncryptedResponse> search(
                @RequestParam(required = false) String filterData,
                @RequestParam(required = false) String filterIv,
                @PageableDefault(size = 20) Pageable pageable) {

            try {
                TipoVeiculoFilter filter = null;

                if (filterData != null && filterIv != null) {
                    String decrypted = encryptionService.decryptFromJson(filterData, filterIv);
                    filter = objectMapper.readValue(decrypted, TipoVeiculoFilter.class);
                }

                Page<TipoVeiculoDTO> page = tipoVeiculoService.search(filter, pageable);
                ApiResponse<Page<TipoVeiculoDTO>> response = ApiResponse.success(page);

                return createEncryptedResponse(response, HttpStatus.OK);

            } catch (Exception e) {
                log.error("Erro ao buscar tipoVeiculos: {}", e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        private <T> T decryptRequest(EncryptedRequest encryptedRequest, Class<T> valueType) throws Exception {
            String decrypted = encryptionService.decryptFromJson(encryptedRequest.data(), encryptedRequest.iv());
            return objectMapper.readValue(decrypted, valueType);
        }

        private ResponseEntity<EncryptedResponse> createEncryptedResponse(ApiResponse<?> response, HttpStatus status) {
            try {
                String json = objectMapper.writeValueAsString(response);
                String encrypted = encryptionService.encrypt(json);
                String[] parts = encrypted.split(":");

                return ResponseEntity.status(status)
                        .body(new EncryptedResponse(parts[0], parts[1], LocalDateTime.now().toString()));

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
    