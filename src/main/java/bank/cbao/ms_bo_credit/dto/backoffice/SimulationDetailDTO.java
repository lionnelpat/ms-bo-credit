package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Détail complet d'une simulation pour le back-office. Clés JSON en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record SimulationDetailDTO(
        Long id,
        String codePays,
        String produitCode,
        String produitNom,
        String methodeCalcul,
        BigDecimal montant,
        Integer dureeMois,
        BigDecimal tauxSaisi,
        BigDecimal coefficientTaxe,
        BigDecimal tauxEffectif,
        BigDecimal montantEcheance,
        BigDecimal montantTotalCredit,
        BigDecimal montantTotalInterets,
        BigDecimal salaire,
        BigDecimal tauxEndettement,
        Boolean alerteEndettement,
        String statut,
        String canal,
        LocalDateTime dateSimulation,
        ProspectDetailDTO prospect
) {
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ProspectDetailDTO(
            Long id,
            String nom,
            String prenom,
            String email,
            String telephone,
            String zoneCode,
            String zoneLibelle,
            LocalDateTime dateContact
    ) {}
}
