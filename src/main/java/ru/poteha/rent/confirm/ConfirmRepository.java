package ru.poteha.rent.confirm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.poteha.rent.confirm.impl.jpa.Confirm;

import java.util.UUID;

public interface ConfirmRepository extends JpaRepository<Confirm, UUID> {

    @Modifying
    @Query("update Confirm c set c.notification.id = :notificationId where c.id = :confirmId")
    void updateNotificationByConfirm(UUID notificationId, UUID confirmId);

    @Modifying
    @Query("delete from Confirm c where c.expiresIn < :currentTime")
    int deleteExpired(@Param("currentTime") long currentTime);
}
