package bank.cbao.ms_bo_credit.dto.response;

import bank.cbao.ms_bo_credit.domain.enums.MethodeCalcul;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Vue détaillée d'une configuration de crédit : crédit source, paramétrage et relations.
 */
public record CreditConfigResponseDTO(
        UUID id,
        UUID creditId,
        String code,
        String libelle,
        String description,
        StatutCredit statut,
        MethodeCalcul methodeCalcul,
        BigDecimal montantMin,
        BigDecimal montantMax,
        BigDecimal tauxMin,
        BigDecimal tauxMax,
        Integer dureeMin,
        Integer dureeMax,
        BigDecimal tauxStandard,
        String codePays,
        String libellePays,
        UUID typeCreditId,
        String typeCreditCode,
        String typeCreditLibelle,
        LocalDateTime createdAt,
        String createdBy,
        LocalDateTime updatedAt,
        String updatedBy
) {}
