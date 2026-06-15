package bank.cbao.ms_bo_credit.dto.request;

import bank.cbao.ms_bo_credit.domain.enums.MethodeCalcul;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Création d'une configuration de crédit à partir d'un crédit du catalogue.
 * Seul {@code creditId} est obligatoire ; le paramétrage peut être complété ensuite.
 */
public record CreditConfigRequestDTO(

        @NotNull(message = "L'identifiant du crédit (catalogue) est obligatoire")
        UUID creditId,

        @Size(max = 500, message = "La description ne peut excéder 500 caractères")
        String description,

        String codePays,

        UUID typeCreditId,

        MethodeCalcul methodeCalcul,

        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant minimum doit être supérieur à 0")
        BigDecimal montantMin,

        BigDecimal montantMax,

        @DecimalMin(value = "0.0", inclusive = false, message = "Le taux minimum doit être supérieur à 0")
        BigDecimal tauxMin,

        BigDecimal tauxMax,

        @Min(value = 1, message = "La durée minimum doit être d'au moins 1 mois")
        Integer dureeMin,

        @Min(value = 1, message = "La durée maximum doit être d'au moins 1 mois")
        Integer dureeMax,

        BigDecimal tauxStandard
) {
    /** Vue paramétrage seule (sans creditId), pour réutiliser la logique de validation/mapping. */
    public CreditParametrageRequestDTO toParametrage() {
        return new CreditParametrageRequestDTO(
                description, codePays, typeCreditId, methodeCalcul,
                montantMin, montantMax, tauxMin, tauxMax, dureeMin, dureeMax, tauxStandard);
    }
}
