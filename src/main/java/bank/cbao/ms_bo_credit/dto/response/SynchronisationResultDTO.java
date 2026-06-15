package bank.cbao.ms_bo_credit.dto.response;

/**
 * Bilan d'une synchronisation des crédits depuis Amplitude.
 */
public record SynchronisationResultDTO(
        int totalRecus,
        int nouveaux,
        int misAJour
) {}
