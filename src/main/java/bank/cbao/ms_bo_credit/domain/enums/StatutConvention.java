package bank.cbao.ms_bo_credit.domain.enums;

/**
 * Cycle de vie d'une convention employeur.
 * À la création, le statut est {@link #EN_ATTENTE_VALIDATION} (RG7).
 */
public enum StatutConvention {
    EN_ATTENTE_VALIDATION,
    ACTIVE,
    REJETEE,
    SUSPENDUE,
    EXPIREE,
    ARCHIVE
}
