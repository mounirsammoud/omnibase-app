package fr.omnilog.omnibase_api.event.repository;

import fr.omnilog.omnibase_api.event.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event,Long> {

    Optional<Event> findByIdAndIsDeletedFalse(Long id);

    List<Event> findAllByIsDeletedFalseOrderByIdDesc();

}
