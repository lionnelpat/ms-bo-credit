package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.util.List;

/**
 * Performance par zone géographique. Clés en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record PerformanceZoneDTO(
        List<ZoneDTO> zones
) {
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ZoneDTO(
            String zoneCode,
            String zoneLibelle,
            long leads,
            BigDecimal montantMoyen,
            double tauxConversionPct
    ) {}
}
