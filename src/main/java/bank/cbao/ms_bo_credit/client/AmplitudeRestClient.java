package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.config.AmplitudeProperties;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import bank.cbao.ms_bo_credit.exception.AmplitudeIndisponibleException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

/**
 * Client HTTP réel vers le core banking Amplitude.
 * Actif lorsque {@code amplitude.stub-enabled=false}.
 */
@Slf4j
@Component
@ConditionalOnProperty(name = "amplitude.stub-enabled", havingValue = "false")
public class AmplitudeRestClient implements AmplitudeClient {

    private final RestClient restClient;
    private final AmplitudeProperties properties;

    public AmplitudeRestClient(AmplitudeProperties properties) {
        this.properties = properties;
        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .build();
    }

    @Override
    public List<AmplitudeCreditDTO> fetchCredits() {
        try {
            log.info("Amplitude — appel GET {}{}", properties.getBaseUrl(), properties.getCreditsPath());
            List<AmplitudeCreditDTO> credits = restClient.get()
                    .uri(properties.getCreditsPath())
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});
            return credits != null ? credits : List.of();
        } catch (RestClientException ex) {
            log.error("Échec de l'appel au core banking Amplitude", ex);
            throw new AmplitudeIndisponibleException(
                    "Le core banking Amplitude est indisponible : " + ex.getMessage());
        }
    }
}
