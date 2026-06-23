package bank.cbao.ms_bo_credit.dto.response;

/**
 * Résultat de la vérification d'un indice client dans le core banking (RG3/RG4).
 */
public record ClientVerificationDTO(
        String indiceClient,
        String raisonSociale,
        String secteurActivite,
        boolean existe
) {}
