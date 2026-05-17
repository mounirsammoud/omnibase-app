package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.user.dto.RoleDto;
import fr.omnilog.omnibase_api.user.service.RolesService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@CrossOrigin("*")
public class RolesController {
    private static final Logger LOGGER = LogManager.getLogger(RolesController.class);

    private final RolesService rolesService;

    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping
    @ResponseBody
    public List<RoleDto> roles() {
        try {
            return this.rolesService.findAll();
        } catch (Exception e) {
            LOGGER.error("get roles", e);
        }
        return null;
    }
}
