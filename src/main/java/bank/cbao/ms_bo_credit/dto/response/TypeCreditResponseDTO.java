package bank.cbao.ms_bo_credit.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TypeCreditResponseDTO(
        UUID id,
        String code,
        String codePays,
        String libellePays,
        String libelle,
        String description,
        Boolean actif,
        BigDecimal montantMin,
        BigDecimal montantMax,
        Integer dureeMinMois,
        Integer dureeMaxMois,
        BigDecimal tauxNominalMin,
        BigDecimal tauxNominalMax,
        BigDecimal tauxNominalDefaut,
        BigDecimal coefficientTaxe,
        LocalDateTime createdAt,
        String createdBy,
        LocalDateTime updatedAt,
        String updatedBy
) {}
