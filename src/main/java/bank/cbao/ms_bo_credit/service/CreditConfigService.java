package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import bank.cbao.ms_bo_credit.dto.request.CreditConfigRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.CreditParametrageRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigSummaryDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

/**
 * Gestion du paramétrage des crédits (configurations).
 */
public interface CreditConfigService {

    /** Crée une configuration à partir d'un crédit du catalogue (statut BROUILLON). */
    CreditConfigResponseDTO creer(CreditConfigRequestDTO dto);

    /** Met à jour le paramétrage métier d'une configuration. */
    CreditConfigResponseDTO modifierParametrage(UUID id, CreditParametrageRequestDTO dto);

    /** Détail d'une configuration, paramétrage et relations inclus. */
    CreditConfigResponseDTO trouverParId(UUID id);

    /** Recherche (code/libellé) + filtres (pays, type, statut). */
    Page<CreditConfigResponseDTO> rechercher(String q, String codePays, UUID typeCreditId,
                                            StatutCredit statut, Pageable pageable);

    /** Change le statut d'une configuration (activer / désactiver / etc.). */
    CreditConfigResponseDTO changerStatut(UUID id, StatutCredit statut);
}
