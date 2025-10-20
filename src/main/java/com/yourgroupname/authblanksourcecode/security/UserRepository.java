package com.yourgroupname.authblanksourcecode.security;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yourgroupname.authblanksourcecode.models.UserObj;

public interface UserRepository extends JpaRepository<UserObj, String> {
    UserObj findByUsername(String username);
}

