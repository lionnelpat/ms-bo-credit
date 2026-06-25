package bank.cbao.ms_bo_credit.dto.request;

import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Données de création d'une convention employeur.
 * La raison sociale et le secteur d'activité ne sont pas fournis ici : ils
 * proviennent du core banking via l'indice client (RG4). Les cohérences de
 * durées (vs crédit) et de dates (RG9/RG10) sont validées côté service.
 */
public record ConventionRequestDTO(

        @NotBlank(message = "L'indice client de l'employeur est obligatoire")
        String indiceClient,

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
