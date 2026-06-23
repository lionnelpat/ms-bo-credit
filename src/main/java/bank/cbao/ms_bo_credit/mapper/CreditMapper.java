package bank.cbao.ms_bo_credit.mapper;

import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditCatalogDTO;
import org.springframework.stereotype.Component;

/**
 * Mapping du catalogue core banking (entité {@link Credit}).
 */
@Component
public class CreditMapper {

    /** Crée un crédit du catalogue à partir des données Amplitude (code + libellé). */
    public Credit fromAmplitude(AmplitudeCreditDTO dto) {
        return Credit.builder()
                .code(dto.code().toUpperCase().trim())
                .libelle(dto.libelle())
                .build();
    }

    public CreditCatalogDTO toDto(Credit c) {
        return new CreditCatalogDTO(c.getId(), c.getCode(), c.getLibelle());
    }
}
