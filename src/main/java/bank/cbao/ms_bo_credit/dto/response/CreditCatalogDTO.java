package bank.cbao.ms_bo_credit.dto.response;

import java.util.UUID;

/**
 * Crédit du catalogue core banking (lecture seule).
 */
public record CreditCatalogDTO(
        UUID id,
        String code,
        String libelle
) {}
