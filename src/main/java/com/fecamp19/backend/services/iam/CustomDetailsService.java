package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.models.iam.Permission;
import com.fecamp19.backend.models.iam.Role;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.iam.UserRepository;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CustomDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CacheManager cacheManager;

    // AuthenticationProvider call -> SecurityContextHolder check @PreAuthorize
    @Override
    @Cacheable(value = "userDetails", key = "#username")
    @NullMarked
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsernameWithRoles(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return buildUserDetails(user);
    }

    public void warmupCache() {
        Cache cache = cacheManager.getCache("userDetails");
        if (cache == null) return;
        userRepository.findAllWithRoles()
                .forEach(user -> cache.put(user.getUsername(), buildUserDetails(user)));
    }

    private UserDetails buildUserDetails(User user) {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();

        user.getRoles().forEach(userRole -> {
            Role role = userRole.getRole();
            // add Role (begin with ROLE_ for hasRole)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()));

            // add Permissions (for hasAuthority)

            role.getRolePermissions().forEach(rolePermission -> {
                Permission permission = rolePermission.getPermission();
                authorities.add(new SimpleGrantedAuthority(permission.getPermissionType()));
            });
        });

        return new UserPrincipal(
                user.getId(),
                user.getUsername(),
                user.getPassword(), // Hash Password
                authorities
        );
    }
}
