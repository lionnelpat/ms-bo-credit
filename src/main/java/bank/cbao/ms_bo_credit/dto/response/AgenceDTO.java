package bank.cbao.ms_bo_credit.dto.response;

/**
 * Agence : code métier, code secondaire (unique) et nom.
 */
public record AgenceDTO(
        String code,
        String codeSecondaire,
        String nom
) {}
