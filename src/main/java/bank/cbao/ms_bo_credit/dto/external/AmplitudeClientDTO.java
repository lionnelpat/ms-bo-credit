package bank.cbao.ms_bo_credit.dto.external;

/**
 * Client (employeur) tel qu'exposé par le core banking Amplitude.
 */
public record AmplitudeClientDTO(
        String indice,
        String raisonSociale,
        String secteurActivite
) {}
