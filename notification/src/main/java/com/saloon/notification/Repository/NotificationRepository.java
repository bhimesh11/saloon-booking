package com.saloon.notification.Repository;

import com.saloon.notification.model.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity,Long> {

   List<NotificationEntity> findByUserId(Long userId);
   List<NotificationEntity> findBySaloonId(Long saloonId);


}
