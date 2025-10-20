package com.yourgroupname.authblanksourcecode.security;

import java.io.IOException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) throws Exception{
        //Security configuration with roles
        http.

            authorizeHttpRequests(auth -> auth
                .requestMatchers("/login").permitAll() //Everybody can access the login page
                .requestMatchers("/admin").hasRole("ADMIN") //Only users with the admin role can access the admin page
                .anyRequest().authenticated() //All request must be authenticated if not explixtly stated otherwise before
            )
            .formLogin(form -> form
                .loginPage("/login") //Custom login page
                .failureHandler(new AuthenticationFailureHandler() {
                    @Override
                    public void onAuthenticationFailure(HttpServletRequest request,
                                                        HttpServletResponse response,
                                                        AuthenticationException exception) throws IOException, ServletException {

                        if (exception instanceof org.springframework.security.core.userdetails.UsernameNotFoundException) {
                            response.sendRedirect("/login?error=usernotfound");
                        } else if (exception instanceof org.springframework.security.authentication.BadCredentialsException) {
                            response.sendRedirect("/login?error=badcredentials");
                        } else {
                            response.sendRedirect("/login?error=unknown");
                        }
                    }
                })
                .successHandler(new AuthenticationSuccessHandler(){
                    @Override
                    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException{
                        String redirectURL = request.getContextPath();

                        //If the logged user has the admin role he geets redirected to the admin page otherwise to the login success page
                        if (authentication.getAuthorities().stream()
                                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                            redirectURL = "/admin";
                        }else {
                            if(authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_MODERATOR"))){
                                redirectURL = "/moderator";
                            }else{
                                redirectURL = "/loginsuccess";
                            }
                        }
                        response.sendRedirect(redirectURL);
                    }

                })
            ).authenticationProvider(authenticationProvider(userDetailsService, passwordEncoder));



        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        authProvider.setHideUserNotFoundExceptions(false);
        return authProvider;
    }
}
