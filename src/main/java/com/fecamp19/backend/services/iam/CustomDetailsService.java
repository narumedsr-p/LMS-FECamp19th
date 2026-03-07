package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.models.iam.Permission;
import com.fecamp19.backend.models.iam.Role;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.iam.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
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

    // AuthenticationProvider call -> SecurityContextHolder check @PreAuthorize
    @Override
    @Transactional // Lazy Loading
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return buildUserDetails(user);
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

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(), // hash password
                authorities
        );
    }
}
