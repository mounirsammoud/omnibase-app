package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.user.dto.RoleDto;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.repository.RolesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolesService {
    private final RolesRepository rolesRepository;

    public List<RoleDto> findAll() {
        return this.rolesRepository.findAll().stream()
                .map(UserMapper::roleToDto)
                .collect(Collectors.toList());
    }
}
