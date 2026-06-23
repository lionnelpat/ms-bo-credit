package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.dto.response.ZoneAvecAgencesDTO;

import java.util.List;

public interface ZoneService {

    /** Liste toutes les zones avec, pour chacune, l'ensemble de ses agences. */
    List<ZoneAvecAgencesDTO> listerZonesAvecAgences();
}
