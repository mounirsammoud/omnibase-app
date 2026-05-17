package fr.omnilog.omnibase_api.user.repository;

import fr.omnilog.omnibase_api.user.entity.UserSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserSkillRepository extends JpaRepository<UserSkill, String> {
    List<UserSkill> findAllByUserId(Long id);
}
