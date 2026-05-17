package fr.omnilog.omnibase_api.security.service;

import fr.omnilog.omnibase_api.security.model.CustomUserDetails;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.UserPermissionRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserPermissionRepository userPermissionRepository;
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc(username)
                .orElseThrow(() -> new UsernameNotFoundException(" User non trouvé. "));
        List<Permission> permissions = userPermissionRepository.findPermissionByUserId(user.getId());
        return new CustomUserDetails(user,permissions);
    }
}
