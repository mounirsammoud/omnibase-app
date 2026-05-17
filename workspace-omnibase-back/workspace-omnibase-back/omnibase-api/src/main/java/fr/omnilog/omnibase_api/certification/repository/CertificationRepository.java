package fr.omnilog.omnibase_api.certification.repository;

import fr.omnilog.omnibase_api.certification.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Long> {

    Optional<Certification> findByIdAndIsDeletedFalse(Long id);

    List<Certification> findAllByIsDeletedFalseOrderByIdDesc();

    List<Certification> findAllByConsultantIdAndIsDeletedFalseOrderByIdDesc(Long consultantId);

    Optional<Certification> findByConsultantIdAndFormationIdAndIsDeletedFalse(Long consultantId, Long formationId);
}
