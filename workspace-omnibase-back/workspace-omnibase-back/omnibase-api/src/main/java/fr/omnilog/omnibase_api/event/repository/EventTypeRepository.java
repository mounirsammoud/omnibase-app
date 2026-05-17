package fr.omnilog.omnibase_api.event.repository;

import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.EventType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EventTypeRepository extends JpaRepository<EventType,Long> {


}
