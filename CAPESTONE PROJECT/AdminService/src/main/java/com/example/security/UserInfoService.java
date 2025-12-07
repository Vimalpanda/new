package com.example.security;

import com.example.entity.Admin;
import com.example.repository.AdminRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service // <--- THIS ANNOTATION IS CRITICAL. DO NOT MISS IT.
public class UserInfoService implements UserDetailsService {
    
    @Autowired
    private AdminRepository adminRepo; 

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        // 1. Try to find an Admin first
        Admin admin = adminRepo.findByUsername(username);
        if (admin != null) {
            return new User(
                    admin.getUsername(), 
                    admin.getPassword(), 
                    Collections.singleton(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }
        // 3. User not found in either table
        throw new UsernameNotFoundException("User not found: " + username);
    }
}