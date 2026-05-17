package fr.omnilog.omnibase_api.formation.repository;

import fr.omnilog.omnibase_api.formation.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {

    Optional<Formation> findByIdAndIsDeletedFalse(Long id);

    List<Formation> findAllByIsDeletedFalseOrderByIdDesc();

    @Query("SELECT DISTINCT f FROM Formation f JOIN f.participants p WHERE p.id = :consultantId AND f.isDeleted = false ORDER BY f.id DESC")
    List<Formation> findAllByConsultantIdAndIsDeletedFalse(@Param("consultantId") Long consultantId);
}

