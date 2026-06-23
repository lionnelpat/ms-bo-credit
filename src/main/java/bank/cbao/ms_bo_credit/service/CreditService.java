package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.dto.response.CreditCatalogDTO;
import bank.cbao.ms_bo_credit.dto.response.SynchronisationResultDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Catalogue de crédits provenant du core banking Amplitude (lecture seule + sync).
 */
public interface CreditService {

    /**
     * Récupère les crédits depuis Amplitude et met à jour le catalogue local
     * (upsert : nouveaux insérés, libellés des existants rafraîchis).
     */
    SynchronisationResultDTO synchroniserDepuisAmplitude();

    /** Liste paginée du catalogue, avec recherche optionnelle (code/libellé). */
    Page<CreditCatalogDTO> listerCatalogue(String q, Pageable pageable);
}
