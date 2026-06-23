package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.config.NotificationProperties;
import bank.cbao.ms_bo_credit.domain.entity.Convention;
import bank.cbao.ms_bo_credit.domain.entity.Notification;
import bank.cbao.ms_bo_credit.dto.external.EmailDTO;
import bank.cbao.ms_bo_credit.repository.NotificationRepository;
import bank.cbao.ms_bo_credit.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationProperties properties;
    private final RestClient restClient;

    public NotificationServiceImpl(NotificationRepository notificationRepository,
                                   NotificationProperties properties) {
        this.notificationRepository = notificationRepository;
        this.properties = properties;
        this.restClient = RestClient.create();
    }

    @Override
    public void notifierSoumissionConvention(Convention convention) {
        String sujet = "Nouvelle convention à valider — " + convention.getRaisonSociale();
        String message = ("Une convention pour l'employeur '%s' (indice %s) a été soumise "
                + "et attend votre validation.")
                .formatted(convention.getRaisonSociale(), convention.getIndiceClient());

        // 1) Notification interne (toujours persistée)
        Notification notification = Notification.builder()
                .destinataireRole(properties.getResponsablePlateformeRole())
                .sujet(sujet)
                .message(message)
                .type("CONVENTION_SOUMISE")
                .referenceId(convention.getId())
                .build();
        notificationRepository.save(notification);
        log.info("Notification interne créée pour le rôle '{}' (convention {})",
                properties.getResponsablePlateformeRole(), convention.getId());

        // 2) Email optionnel (best-effort : n'interrompt pas la création de la convention)
        envoyerEmailSiConfigure(sujet, message);
    }

    private void envoyerEmailSiConfigure(String sujet, String message) {
        if (!properties.isEmailEnabled()) {
            return;
        }
        if (properties.getResponsablePlateformeEmail() == null
                || properties.getMailBaseUrl() == null) {
            log.warn("Email activé mais destinataire ou URL non configurés — email ignoré");
            return;
        }
        try {
            restClient.post()
                    .uri(properties.getMailBaseUrl() + properties.getMailApiPath())
                    .body(new EmailDTO(properties.getResponsablePlateformeEmail(), sujet, message))
                    .retrieve()
                    .toBodilessEntity();
            log.info("Email de notification envoyé à {}", properties.getResponsablePlateformeEmail());
        } catch (RestClientException ex) {
            log.error("Échec de l'envoi de l'email de notification (non bloquant)", ex);
        }
    }
}
