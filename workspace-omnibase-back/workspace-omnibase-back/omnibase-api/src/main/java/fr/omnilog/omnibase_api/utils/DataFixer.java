package fr.omnilog.omnibase_api.utils;

import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.agence.repository.AgencyRepository;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.entity.Role;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.FunctionRepository;
import fr.omnilog.omnibase_api.user.repository.RolesRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component

@RequiredArgsConstructor
public class DataFixer implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;
    private final UserRepository userRepository;
    private final RolesRepository rolesRepository;
    private final FunctionRepository functionRepository;
    private final AgencyRepository agencyRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("Starting Data Fixer...");

        // 1. Ensure Roles exist
        ensureRole(1L, "ADMIN", "Administrateur");
        ensureRole(2L, "USER", "Utilisateur");
        ensureRole(3L, "MANAGER", "Manager");

        // Ensure Admin User exists via SQL to avoid NonUniqueResultException
        int adminCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM _user WHERE email = 'admin@omnilog.fr' AND deleted = false", Integer.class);
        if (adminCount == 0) {
            User user = new User();
            user.setEmail("admin@omnilog.fr");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setFirstName("Admin");
            user.setLastName("Omnibase");
            user.setDeleted(false);
            rolesRepository.findById(1L).ifPresent(user::setRole);
            userRepository.save(user);
        } else {
            jdbcTemplate.execute("UPDATE _user SET password = '" + passwordEncoder.encode("123456") + "' WHERE email = 'admin@omnilog.fr' AND deleted = false");
        }
        // 1.5 Ensure Ala Cherif (User ID 1) has password '123456'
        jdbcTemplate.execute("UPDATE _user SET password = '" + passwordEncoder.encode("123456") + "' WHERE id = 1");

        // We found only one account earlier, so we will transform it to the correct email.
        jdbcTemplate.execute("UPDATE _user SET deleted = false, email = 'mounirsammoud773@gmail.com', password = '" + passwordEncoder.encode("123456") + "' WHERE email = 'deleted_mounir.sammoud773@gmail.com' OR email = 'mounir.sammoud773@gmail.com'");

        System.out.println("DEBUG USERS FINAL:");
        jdbcTemplate.query("SELECT id, email, deleted FROM _user WHERE email LIKE '%mounir%'", (rs, rowNum) -> {
            System.out.println("USER: " + rs.getLong("id") + " - " + rs.getString("email") + " - Deleted: " + rs.getBoolean("deleted"));
            return null;
        });

        // 2. Ensure Functions exist
        ensureFunction(1L, "DIRECTOR", "Directeur");
        ensureFunction(2L, "ASSISTANT_DIRECTOR", "Directeur Adjoint");
        ensureFunction(3L, "AGENCY_DIRECTOR", "Directeur d'agence");
        ensureFunction(4L, "COMMERCIAL", "Commercial");
        ensureFunction(5L, "HR_DIRECTOR", "Directeur Ressource Humaine");
        ensureFunction(6L, "HR", "Ressource Humaine");
        ensureFunction(7L, "RECRUITMENT_OFFICER", "Chargé de recrutement");
        ensureFunction(8L, "CTO", "CTO");
        ensureFunction(9L, "CONSULTANT", "Consultant");

        // 3. Fix orphaned FKs in _user via SQL (faster for bulk)
        jdbcTemplate.execute("UPDATE _user SET role_id = NULL WHERE role_id IS NOT NULL AND role_id NOT IN (SELECT id FROM _role)");
        jdbcTemplate.execute("UPDATE _user SET \"function\" = NULL WHERE \"function\" IS NOT NULL AND \"function\" NOT IN (SELECT id FROM _function)");
        jdbcTemplate.execute("UPDATE _user SET agency_id = NULL WHERE agency_id IS NOT NULL AND agency_id NOT IN (SELECT id FROM agency)");
        jdbcTemplate.execute("UPDATE _user SET manager_id = NULL WHERE manager_id IS NOT NULL AND manager_id NOT IN (SELECT id FROM _user)");

        // 4. Seed Permissions
        List<String> permNames = List.of("VIEW_DASHBOARD", "VIEW_CONSULTANT", "VIEW_ADMINISTRATION", "VIEW_CLIENT", "VIEW_EVENT", "VIEW_PARAMETRAGE");
        for (String pName : permNames) {
            jdbcTemplate.execute("INSERT INTO permission (id, name) SELECT COALESCE((SELECT MAX(id) FROM permission), 0) + 1, '" + pName + "' WHERE NOT EXISTS (SELECT 1 FROM permission WHERE name = '" + pName + "')");
        }

        // 5. Assign to all users with role 'ADMIN' or 'MANAGER' or specific emails
        for (String pName : permNames) {
            jdbcTemplate.execute(
                "INSERT INTO user_permission (id, _user_id, permission_id, is_deleted) " +
                "SELECT COALESCE((SELECT MAX(id) FROM user_permission), 0) + ROW_NUMBER() OVER(), u.id, p.id, false " +
                "FROM _user u " +
                "JOIN permission p ON p.name = '" + pName + "' " +
                "WHERE (u.email = 'admin@omnilog.fr' OR u.email = 'ala.cherif@omnilog.fr' OR u.email LIKE '%sammoud%') " +
                "AND NOT EXISTS (SELECT 1 FROM user_permission up WHERE up._user_id = u.id AND up.permission_id = p.id)"
            );
        }

        System.out.println("Data Fixer completed.");
    }

    private void ensureRole(Long id, String name, String resume) {
        if (rolesRepository.findById(id).isEmpty()) {
            Role role = new Role();
            role.setId(id);
            role.setName(name);
            role.setNameResume(resume);
            rolesRepository.save(role);
        }
    }

    private void ensureFunction(Long id, String code, String name) {
        if (functionRepository.findById(id).isEmpty()) {
            Function function = new Function();
            function.setId(id);
            function.setCode(code);
            function.setName(name);
            function.setNameResume(name);
            functionRepository.save(function);
        }
    }
}
