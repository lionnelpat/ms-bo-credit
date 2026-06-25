package bank.cbao.ms_bo_credit.dto.response;

import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Vue allégée d'une convention pour la liste (CRED-70).
 */
public record ConventionSummaryDTO(
        UUID id,
        String indiceClient,
        String raisonSociale,
        TypeEmployeur typeEmployeur,
        String creditCode,
        String creditLibelle,
        StatutConvention statut,
        LocalDate dateDebutValidite,
        LocalDate dateFinValidite
) {}
