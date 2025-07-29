package ru.poteha.rent.confirm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.poteha.rent.confirm.impl.jpa.Confirm;

import java.util.UUID;

public interface ConfirmRepository extends JpaRepository<Confirm, UUID> {

    @Modifying
    @Query("UPDATE Confirm c SET c.notification.id = :notificationId WHERE c.id = :confirmId")
    void updateNotificationByConfirm(UUID notificationId, UUID confirmId);
}
