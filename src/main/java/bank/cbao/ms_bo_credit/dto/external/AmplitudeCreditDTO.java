package bank.cbao.ms_bo_credit.dto.external;

/**
 * Représentation d'un crédit tel qu'exposé par le core banking Amplitude.
 * Amplitude ne fournit que le code et le libellé ; le reste est paramétré
 * ensuite dans le back-office.
 */
public record AmplitudeCreditDTO(
        String code,
        String libelle
) {}
