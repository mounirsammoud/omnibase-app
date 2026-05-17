package fr.omnilog.omnibase_api.user.repository;
import fr.omnilog.omnibase_api.user.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    Skill findByName(String name);
    Skill findByColor(String color);
}
