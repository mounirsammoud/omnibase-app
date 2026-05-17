package fr.omnilog.omnibase_api.event.repository;
import fr.omnilog.omnibase_api.event.entity.UserEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserEventRepository extends JpaRepository<UserEvent,Long> {

    UserEvent findByIdAndIsDeletedFalse(Long id);

    UserEvent findByEventIdAndUserIdAndIsDeletedFalse(Long eventId,Long userId);

    UserEvent findByEventIdAndUserId(Long userId,Long eventId);

    List<UserEvent> findByEventIdAndIsDeletedFalse(Long eventId);

    List<UserEvent> findAllByIsDeletedFalse();

    Long countByEventIdAndIsDeletedFalse(Long id);

}
