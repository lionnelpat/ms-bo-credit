package bank.cbao.ms_bo_credit.domain.enums;

/**
 * Cycle de vie d'un crédit dans le back-office.
 * À l'import depuis Amplitude, un crédit démarre en {@link #BROUILLON}.
 */
public enum StatutCredit {
    BROUILLON,
    EN_TEST,
    ACTIF,
    SUSPENDU,
    ARCHIVE
}
