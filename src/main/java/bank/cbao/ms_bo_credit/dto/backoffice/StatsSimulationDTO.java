package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.util.List;

/**
 * Statistiques agrégées des simulations (par statut et produit). Clés en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record StatsSimulationDTO(
        String codePays,
        long total,
        long soumises,
        long enCours,
        long traitees,
        long annulees,
        long alertesEndettement,
        BigDecimal montantMoyen,
        BigDecimal dureeMoyenneMois,
        BigDecimal tauxEndettementMoyen,
        List<StatProduitDTO> repartitionParProduit
) {
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record StatProduitDTO(
            String produitCode,
            String produitNom,
            long count
    ) {}
}
