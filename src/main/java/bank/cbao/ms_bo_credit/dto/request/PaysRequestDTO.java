package bank.cbao.ms_bo_credit.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PaysRequestDTO(

        @NotBlank(message = "Le code pays est obligatoire")
        @Size(min = 2, max = 3, message = "Le code pays doit contenir 2 à 3 caractères")
        String codePays,

        @NotBlank(message = "Le libellé est obligatoire")
        @Size(max = 100, message = "Le libellé ne peut excéder 100 caractères")
        String libelle,

        @NotBlank(message = "La devise est obligatoire")
        @Size(max = 10, message = "La devise ne peut excéder 10 caractères")
        String devise,

        @NotNull(message = "Le taux TVA est obligatoire")
        @DecimalMin(value = "0.0", inclusive = true, message = "Le taux TVA doit être positif")
        @DecimalMax(value = "100.0", message = "Le taux TVA ne peut excéder 100%")
        BigDecimal tauxTva,

        @NotNull(message = "Le taux d'usure maximum est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le taux d'usure doit être supérieur à 0")
        BigDecimal tauxUsureMax,

        Boolean actif
) {}
