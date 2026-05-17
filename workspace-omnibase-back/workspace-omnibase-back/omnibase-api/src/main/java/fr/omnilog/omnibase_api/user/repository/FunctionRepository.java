package fr.omnilog.omnibase_api.user.repository;

import fr.omnilog.omnibase_api.user.entity.Function;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FunctionRepository extends JpaRepository<Function, Long> {
    Function findByCode(String code);
    List<Function> findByCodeIn(List<String> codes);

    List<Function> findByCodeNotIn(List<String> codes);
}
