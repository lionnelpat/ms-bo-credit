package bank.cbao.ms_bo_credit.mapper;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class PaysMapper {

    public Pays toEntity(PaysRequestDTO dto) {
        return Pays.builder()
                .codePays(dto.codePays().toUpperCase().trim())
                .libelle(dto.libelle())
                .devise(dto.devise().toUpperCase().trim())
                .tauxTva(dto.tauxTva())
                .tauxUsureMax(dto.tauxUsureMax())
                .actif(dto.actif() != null ? dto.actif() : true)
                .build();
    }

    public void updateEntity(Pays pays, PaysRequestDTO dto) {
        pays.setLibelle(dto.libelle());
        pays.setDevise(dto.devise().toUpperCase().trim());
        pays.setTauxTva(dto.tauxTva());
        pays.setTauxUsureMax(dto.tauxUsureMax());
        if (dto.actif() != null) {
            pays.setActif(dto.actif());
        }
    }

    public PaysResponseDTO toDto(Pays pays) {
        return new PaysResponseDTO(
                pays.getId(),
                pays.getCodePays(),
                pays.getLibelle(),
                pays.getDevise(),
                pays.getTauxTva(),
                pays.getTauxUsureMax(),
                pays.getActif(),
                pays.getCreatedAt(),
                pays.getCreatedBy(),
                pays.getUpdatedAt(),
                pays.getUpdatedBy()
        );
    }
}
