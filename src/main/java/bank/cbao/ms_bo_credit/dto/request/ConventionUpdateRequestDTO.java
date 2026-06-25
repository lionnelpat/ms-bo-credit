package bank.cbao.ms_bo_credit.dto.request;

import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Modification d'une convention. L'identité de l'employeur (indice client,
 * raison sociale, secteur d'activité) provient du core banking et n'est pas
 * modifiable. Toutes les autres valeurs peuvent être ajustées.
 */
public record ConventionUpdateRequestDTO(

        @NotNull(message = "Le type d'employeur est obligatoire")
        TypeEmployeur typeEmployeur,

        @NotNull(message = "Le crédit (configuration) est obligatoire")
        UUID creditConfigId,

        @NotNull(message = "La durée minimum est obligatoire")
        @Min(value = 1, message = "La durée minimum doit être d'au moins 1 mois")
        Integer dureeMin,

        @NotNull(message = "La durée maximum est obligatoire")
        @Min(value = 1, message = "La durée maximum doit être d'au moins 1 mois")
        Integer dureeMax,

        @NotNull(message = "Le taux HT est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le taux HT doit être supérieur à 0")
        BigDecimal tauxHt,

        @DecimalMin(value = "0.0", message = "L'apport ne peut être négatif")
        @DecimalMax(value = "100.0", message = "L'apport ne peut excéder 100%")
        BigDecimal apport,

        @NotNull(message = "Le montant du financement est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le financement doit être supérieur à 0")
        BigDecimal financement,

        @NotNull(message = "Les frais de dossier sont obligatoires")
        @DecimalMin(value = "0.0", message = "Les frais de dossier ne peuvent être négatifs")
        @DecimalMax(value = "100.0", message = "Les frais de dossier (%) ne peuvent excéder 100")
        BigDecimal fraisDossier,

        @DecimalMin(value = "0.0", inclusive = false, message = "La quotité doit être supérieure à 0")
        @DecimalMax(value = "100.0", message = "La quotité ne peut excéder 100%")
        BigDecimal quotite,

        @NotNull(message = "La date de début de validité est obligatoire")
        LocalDate dateDebutValidite,

        LocalDate dateFinValidite,

        @Size(max = 1000, message = "Les observations ne peuvent excéder 1000 caractères")
        String observations
) {}
