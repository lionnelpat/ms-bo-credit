package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.util.List;

/**
 * Volumétrie hebdomadaire (8 semaines glissantes). Clés en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record VolumetrieHebdomadaireDTO(
        List<SemaineDTO> semaines
) {
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record SemaineDTO(
            String label,
            long simulations,
            long leads
    ) {}
}
