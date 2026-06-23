package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.domain.entity.Convention;

public interface NotificationService {

    /**
     * Notifie le responsable plateforme de la soumission d'une convention (RG8) :
     * notification interne persistée + email si configuré.
     */
    void notifierSoumissionConvention(Convention convention);
}
