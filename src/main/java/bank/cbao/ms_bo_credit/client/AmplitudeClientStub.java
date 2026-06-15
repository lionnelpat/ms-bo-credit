package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Stub local du core banking Amplitude — renvoie un jeu de crédits de test.
 * Actif tant que {@code amplitude.stub-enabled} vaut true (valeur par défaut).
 * Remplacé par {@link AmplitudeRestClient} dès que l'endpoint réel est disponible.
 */
@Slf4j
@Component
@ConditionalOnProperty(name = "amplitude.stub-enabled", havingValue = "true", matchIfMissing = true)
public class AmplitudeClientStub implements AmplitudeClient {

    private static final List<AmplitudeCreditDTO> CREDITS_TEST = List.of(
            new AmplitudeCreditDTO("CRED_CONSO", "Crédit Consommation"),
            new AmplitudeCreditDTO("CRED_IMMO", "Crédit Immobilier"),
            new AmplitudeCreditDTO("CRED_AUTO", "Crédit Automobile"),
            new AmplitudeCreditDTO("CRED_TRESO", "Crédit Trésorerie"),
            new AmplitudeCreditDTO("CRED_SCOLAIRE", "Crédit Scolaire"),
            new AmplitudeCreditDTO("CRED_EQUIP", "Crédit Équipement")
    );

    @Override
    public List<AmplitudeCreditDTO> fetchCredits() {
        log.info("Amplitude STUB — retour de {} crédits de test", CREDITS_TEST.size());
        return CREDITS_TEST;
    }
}
