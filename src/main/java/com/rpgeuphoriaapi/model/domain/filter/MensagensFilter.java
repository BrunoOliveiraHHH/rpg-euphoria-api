package com.rpgeuphoriaapi.model.domain.filter;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Filtro para busca de mensagenss")
public class MensagensFilter {

    @Schema(description = "codMsg")
    private Long codMsg;

    @Schema(description = "desMsg (busca parcial)")
    private String desMsg;

    @Schema(description = "datInsercao início")
    private LocalDateTime datInsercaoInicio;

    @Schema(description = "datInsercao fim")
    private LocalDateTime datInsercaoFim;

}