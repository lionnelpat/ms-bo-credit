package bank.cbao.ms_bo_credit.dto.response;

import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;

import java.util.UUID;

/**
 * Vue allégée d'une configuration de crédit pour les listes et recherches.
 */
public record CreditConfigSummaryDTO(
        UUID id,
        UUID creditId,
        String code,
        String libelle,
        String codePays,
        String typeCreditCode,
        StatutCredit statut
) {}
