package bank.cbao.ms_bo_credit.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TypeCreditRequestDTO(

        @NotBlank(message = "Le code est obligatoire")
        @Size(max = 50, message = "Le code ne peut excéder 50 caractères")
        String code,

        @NotBlank(message = "Le code pays est obligatoire")
        String codePays,

        @NotBlank(message = "Le libellé est obligatoire")
        @Size(max = 150, message = "Le libellé ne peut excéder 150 caractères")
        String libelle,

        @Size(max = 500, message = "La description ne peut excéder 500 caractères")
        String description,

        Boolean actif,

        @NotNull(message = "Le montant minimum est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant minimum doit être supérieur à 0")
        BigDecimal montantMin,

        @NotNull(message = "Le montant maximum est obligatoire")
        BigDecimal montantMax,

        @NotNull(message = "La durée minimum est obligatoire")
        @Min(value = 1, message = "La durée minimum doit être d'au moins 1 mois")
        Integer dureeMinMois,

        @NotNull(message = "La durée maximum est obligatoire")
        @Min(value = 1, message = "La durée maximum doit être d'au moins 1 mois")
        Integer dureeMaxMois,

        @NotNull(message = "Le taux nominal minimum est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le taux nominal minimum doit être supérieur à 0")
        BigDecimal tauxNominalMin,

        @NotNull(message = "Le taux nominal maximum est obligatoire")
        BigDecimal tauxNominalMax,

        @NotNull(message = "Le taux nominal par défaut est obligatoire")
        BigDecimal tauxNominalDefaut,

        @NotNull(message = "Le coefficient de taxe est obligatoire")
        @DecimalMin(value = "1.0", inclusive = true, message = "Le coefficient de taxe doit être au moins 1")
        BigDecimal coefficientTaxe
) {}
