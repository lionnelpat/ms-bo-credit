package bank.cbao.ms_bo_credit.dto.external;

/**
 * Payload d'envoi d'email vers le service ms-notification.
 */
public record EmailDTO(
        String to,
        String subject,
        String body
) {}
