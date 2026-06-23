package bank.cbao.ms_bo_credit.dto.backoffice;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Élément de liste back-office (simulation + prospect). Clés JSON en snake_case.
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record SimulationListItemDTO(
        Long id,
        String codePays,
        String produitCode,
        String produitNom,
        BigDecimal montant,
        Integer dureeMois,
        BigDecimal montantEcheance,
        BigDecimal tauxSaisi,
        BigDecimal tauxEffectif,
        BigDecimal tauxEndettement,
        Boolean alerteEndettement,
        String statut,
        String canal,
        LocalDateTime dateSimulation,
        String prospectNom,
        String prospectPrenom,
        String prospectEmail,
        String prospectTelephone,
        String prospectZoneCode,
        String prospectZoneLibelle
) {}
