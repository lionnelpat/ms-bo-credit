package bank.cbao.ms_bo_credit.dto.response;

import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Vue détaillée d'une convention, incluant l'avertissement de taux non bloquant (RG5).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConventionResponseDTO(
        UUID id,
        String indiceClient,
        String raisonSociale,
        String secteurActivite,
        TypeEmployeur typeEmployeur,
        UUID creditConfigId,
        String creditCode,
        String creditLibelle,
        BigDecimal tauxHt,
        BigDecimal apport,
        BigDecimal financement,
        BigDecimal fraisDossier,
        BigDecimal quotite,
        Integer dureeMin,
        Integer dureeMax,
        LocalDate dateDebutValidite,
        LocalDate dateFinValidite,
        String observations,
        StatutConvention statut,
        /** RG5 : true si le taux HT dépasse le taux standard du crédit. */
        boolean avertissementTaux,
        String messageAvertissement,
        LocalDateTime createdAt,
        String createdBy,
        LocalDateTime updatedAt,
        String updatedBy
) {}
