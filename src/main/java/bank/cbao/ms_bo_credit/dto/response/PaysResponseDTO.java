package bank.cbao.ms_bo_credit.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaysResponseDTO(
        UUID id,
        String codePays,
        String libelle,
        String devise,
        BigDecimal tauxTva,
        BigDecimal tauxUsureMax,
        Boolean actif,
        LocalDateTime createdAt,
        String createdBy,
        LocalDateTime updatedAt,
        String updatedBy
) {}
