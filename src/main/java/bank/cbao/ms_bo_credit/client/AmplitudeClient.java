package bank.cbao.ms_bo_credit.client;

import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;

import java.util.List;

/**
 * Port d'accès au core banking Amplitude.
 * Deux implémentations sélectionnées par configuration ({@code amplitude.stub-enabled}) :
 * un stub local pour le développement et un client HTTP réel pour les autres environnements.
 */
public interface AmplitudeClient {

    /**
     * Récupère la liste des crédits existants dans le core banking.
     * @return liste de crédits (code + libellé), jamais null.
     */
    List<AmplitudeCreditDTO> fetchCredits();
}
