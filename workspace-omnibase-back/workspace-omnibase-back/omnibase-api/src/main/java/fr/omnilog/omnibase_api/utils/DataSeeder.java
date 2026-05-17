package fr.omnilog.omnibase_api.utils;

import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.agence.repository.AgencyRepository;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.repository.ClientRepository;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.entity.Role;
import fr.omnilog.omnibase_api.user.entity.Skill;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.FunctionRepository;
import fr.omnilog.omnibase_api.user.repository.RolesRepository;
import fr.omnilog.omnibase_api.user.repository.SkillRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.event.entity.EventType;
import fr.omnilog.omnibase_api.event.repository.EventTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FunctionRepository functionRepository;
    private final AgencyRepository agencyRepository;
    private final ClientRepository clientRepository;
    private final SkillRepository skillRepository;
    private final RolesRepository rolesRepository;
    private final EventTypeRepository eventTypeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (functionRepository.count() == 0) {
            seedFunctions();
        }
        if (agencyRepository.count() == 0) {
            seedAgencies();
        }
        if (rolesRepository.count() == 0) {
            seedRoles();
        }
        if (skillRepository.count() < 5) {
            seedSkills();
        }
        if (clientRepository.count() == 0) {
            seedClients();
        }
        if (eventTypeRepository.count() == 0) {
            seedEventTypes();
        }
        
        seedUsers();
    }

    private void seedFunctions() {
        Function consultant = new Function();
        consultant.setCode("CONSULTANT");
        consultant.setName("Consultant");
        consultant.setNameResume("CONS");
        functionRepository.save(consultant);

        Function cto = new Function();
        cto.setCode("CTO");
        cto.setName("CTO");
        cto.setNameResume("CTO");
        functionRepository.save(cto);

        Function manager = new Function();
        manager.setCode("MANAGER");
        manager.setName("Manager");
        manager.setNameResume("MGR");
        functionRepository.save(manager);
        
        Function admin = new Function();
        admin.setCode("ADMIN");
        admin.setName("Administrateur");
        admin.setNameResume("ADM");
        functionRepository.save(admin);
    }

    private void seedAgencies() {
        Agency agency = new Agency();
        agency.setName("Omnilog Paris");
        agency.setAddress("Paris, France");
        agencyRepository.save(agency);
    }

    private void seedRoles() {
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        role.setNameResume("ADMIN");
        rolesRepository.save(role);
    }

    private void seedSkills() {
        seedSkill("Java", "#f89820");
        seedSkill("Angular", "#dd0031");
        seedSkill("Docker", "#2496ed");
        seedSkill("JavaScript", "#f7df1e");
        seedSkill("Spring Boot", "#6db33f");
        seedSkill("PostgreSQL", "#336791");
        seedSkill("TypeScript", "#3178c6");
        seedSkill("React", "#61dafb");
        seedSkill("Node.js", "#339933");
        seedSkill("AWS", "#ff9900");
    }

    private void seedSkill(String name, String color) {
        Skill skill = new Skill();
        skill.setName(name);
        skill.setColor(color);
        skillRepository.save(skill);
    }

    private void seedClients() {
        Client client = new Client();
        client.setName("Client A");
        client.setCreatedAt(LocalDate.now());
        clientRepository.save(client);
    }

    private void seedEventTypes() {
        EventType type = new EventType();
        type.setName("Meeting");
        eventTypeRepository.save(type);
    }

    private void seedUsers() {
        if (userRepository.findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc("ala.cherif@omnilog.fr").isEmpty()) {
            User user = new User();
            user.setFirstName("Ala");
            user.setLastName("Cherif");
            user.setEmail("ala.cherif@omnilog.fr");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setCreatedAt(LocalDate.now());
            user.setDeleted(false);
            
            Function adminFunc = functionRepository.findAll().stream()
                    .filter(f -> f.getCode().equals("ADMIN"))
                    .findFirst().orElse(null);
            user.setFunction(adminFunc);
            
            Agency agency = agencyRepository.findAll().stream().findFirst().orElse(null);
            user.setAgency(agency);
            
            userRepository.save(user);
        }
    }
}
