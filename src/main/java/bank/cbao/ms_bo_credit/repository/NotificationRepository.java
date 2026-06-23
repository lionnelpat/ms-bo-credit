package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.Notification;
import bank.cbao.ms_bo_credit.domain.enums.StatutNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    List<Notification> findByDestinataireRoleAndStatut(String destinataireRole, StatutNotification statut);
}
