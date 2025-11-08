package org.burkina.carnet.sante.security;

import org.burkina.carnet.sante.entity.User;
import org.burkina.carnet.sante.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Build authorities from roles and privileges
        List<GrantedAuthority> authorities = new ArrayList<>();

        if (user.getRoles() != null) {
            // Roles as ROLE_<ROLE_NAME>
            user.getRoles().forEach(r -> authorities.add(new SimpleGrantedAuthority("ROLE_" + r.getRole())));

            // Privileges gathered from roles
            user.getRoles().forEach(r -> {
                if (r.getPrivileges() != null) {
                    r.getPrivileges().forEach(p -> authorities.add(new SimpleGrantedAuthority(p.getPrivilege())));
                }
            });
        }

        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities);
    }
}
