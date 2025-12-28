package spring_rest_hello_word.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<spring_rest_hello_word.entity.User> userOpt = userRepository.findByPhoneNumber(username);
        if (userOpt.isEmpty()) {
            userOpt = userRepository.findByEmail(username);
        }
        
        if (userOpt.isEmpty()) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        spring_rest_hello_word.entity.User userEntity = userOpt.get();
        List<GrantedAuthority> authorities = new ArrayList<>();

        if (Boolean.TRUE.equals(userEntity.getIsAdmin())) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        }
        if (Boolean.TRUE.equals(userEntity.getIsStaff())) {
            authorities.add(new SimpleGrantedAuthority("ROLE_STAFF"));
        }
        if (Boolean.TRUE.equals(userEntity.getIsTeacher())) {
            authorities.add(new SimpleGrantedAuthority("ROLE_TEACHER"));
        }
        if (Boolean.TRUE.equals(userEntity.getIsStudent())) {
            authorities.add(new SimpleGrantedAuthority("ROLE_STUDENT"));
        }

        return User.builder()
                .username(userEntity.getPhoneNumber())
                .password(userEntity.getPassword())
                .authorities(authorities)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(Boolean.FALSE.equals(userEntity.getIsActive()))
                .build();
    }
}

