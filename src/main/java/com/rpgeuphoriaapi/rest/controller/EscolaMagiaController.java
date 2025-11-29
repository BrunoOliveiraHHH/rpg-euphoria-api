package com.rpgeuphoriaapi.rest.controller;

    import com.fasterxml.jackson.databind.ObjectMapper;
    import com.rpgeuphoriaapi.model.domain.dto.EscolaMagiaDTO;
    import com.rpgeuphoriaapi.model.domain.filter.EscolaMagiaFilter;
    import com.rpgeuphoriaapi.model.service.EscolaMagiaService;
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
    @RequestMapping("/escolaMagias")
    @RequiredArgsConstructor
    @Tag(name = "EscolaMagias", description = "API para gerenciamento de EscolaMagias")
    public class EscolaMagiaController {

        private final EscolaMagiaService escolaMagiaService;
        private final EncryptionService encryptionService;
        private final ObjectMapper objectMapper;

        @GetMapping
        @Operation(summary = "Listar todos", description = "Retorna lista criptografada")
        public ResponseEntity<EncryptedResponse> findAll() {
            try {
                List<EscolaMagiaDTO> list = escolaMagiaService.findAll();
                ApiResponse<List<EscolaMagiaDTO>> response = ApiResponse.success(list);
                return createEncryptedResponse(response, HttpStatus.OK);
            } catch (Exception e) {
                log.error("Erro ao listar escolaMagias: {}", e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @GetMapping("/{id}")
        @Operation(summary = "Buscar por ID", description = "Retorna criptografado")
        public ResponseEntity<EncryptedResponse> findById(@PathVariable Long id) {
            try {
                return escolaMagiaService.findById(id)
                        .map(dto -> createEncryptedResponse(ApiResponse.success(dto), HttpStatus.OK))
                        .orElse(createErrorResponse("EscolaMagia não encontrado", HttpStatus.NOT_FOUND));
            } catch (Exception e) {
                log.error("Erro ao buscar EscolaMagia ID {}: {}", id, e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @PostMapping
        @Operation(summary = "Criar novo", description = "Cria com dados criptografados")
        public ResponseEntity<EncryptedResponse> create(@RequestBody EncryptedRequest encryptedRequest) {
            try {
                EscolaMagiaDTO dto = decryptRequest(encryptedRequest, EscolaMagiaDTO.class);
                EscolaMagiaDTO created = escolaMagiaService.create(dto);
                ApiResponse<EscolaMagiaDTO> response = ApiResponse.created(created);
                return createEncryptedResponse(response, HttpStatus.CREATED);
            } catch (RuntimeException e) {
                log.error("Erro de negócio ao criar EscolaMagia: {}", e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao criar EscolaMagia: {}", e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @PutMapping("/{id}")
        @Operation(summary = "Atualizar", description = "Atualiza com dados criptografados")
        public ResponseEntity<EncryptedResponse> update(
                @PathVariable Long id,
                @RequestBody EncryptedRequest encryptedRequest) {
            try {
                EscolaMagiaDTO dto = decryptRequest(encryptedRequest, EscolaMagiaDTO.class);

                EscolaMagiaDTO updated = escolaMagiaService.update(id, dto);
                ApiResponse<EscolaMagiaDTO> response = ApiResponse.success(updated, "EscolaMagia atualizado com sucesso");
                return createEncryptedResponse(response, HttpStatus.OK);

            } catch (RuntimeException e) {
                log.error("Erro de negócio ao atualizar EscolaMagia ID {}: {}", id, e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao atualizar EscolaMagia ID {}: {}", id, e.getMessage());
                return createErrorResponse("Erro interno do servidor", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        @DeleteMapping("/{id}")
        @Operation(summary = "Excluir", description = "Exclui por ID")
        public ResponseEntity<EncryptedResponse> delete(@PathVariable Long id) {
            try {
                escolaMagiaService.delete(id);
                ApiResponse<String> response = ApiResponse.success("EscolaMagia excluído com sucesso");
                return createEncryptedResponse(response, HttpStatus.OK);
            } catch (RuntimeException e) {
                log.error("Erro ao excluir EscolaMagia ID {}: {}", id, e.getMessage());
                return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
            } catch (Exception e) {
                log.error("Erro interno ao excluir EscolaMagia ID {}: {}", id, e.getMessage());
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
                EscolaMagiaFilter filter = null;

                if (filterData != null && filterIv != null) {
                    String decrypted = encryptionService.decryptFromJson(filterData, filterIv);
                    filter = objectMapper.readValue(decrypted, EscolaMagiaFilter.class);
                }

                Page<EscolaMagiaDTO> page = escolaMagiaService.search(filter, pageable);
                ApiResponse<Page<EscolaMagiaDTO>> response = ApiResponse.success(page);

                return createEncryptedResponse(response, HttpStatus.OK);

            } catch (Exception e) {
                log.error("Erro ao buscar escolaMagias: {}", e.getMessage());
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
    