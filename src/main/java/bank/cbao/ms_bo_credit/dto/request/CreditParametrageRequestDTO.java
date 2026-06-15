package bank.cbao.ms_bo_credit.dto.request;

import bank.cbao.ms_bo_credit.domain.enums.MethodeCalcul;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Données de paramétrage ajoutées à un crédit importé depuis Amplitude.
 * Tous les champs sont optionnels : le paramétrage peut être progressif.
 * Les cohérences de bornes (min < max) sont validées côté service.
 */
public record CreditParametrageRequestDTO(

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
) {}
