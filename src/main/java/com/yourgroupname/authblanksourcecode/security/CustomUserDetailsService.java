package com.yourgroupname.authblanksourcecode.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.yourgroupname.authblanksourcecode.models.UserObj;

@Service
public class CustomUserDetailsService implements UserDetailsService{
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserObj user =userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Error: User not found");
        }
        // Grants the roles to the logged user
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        if (user.isAdmin()) authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN")); //Don't remove the "ROLE_" prefix otherwise spring can't give the role
        if (user.isUser()) authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        if (user.isModerator()) authorities.add(new SimpleGrantedAuthority("ROLE_MODERATOR"));

        System.out.println("User found: " + user.toString());

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }


}
