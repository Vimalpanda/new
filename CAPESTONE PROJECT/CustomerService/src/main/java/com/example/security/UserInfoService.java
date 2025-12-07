package com.example.security;

import com.example.entity.Customer;
import com.example.repository.CustomerRepository;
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
    private CustomerRepository customerRepo;
    
    // If you are running this as a separate Customer Microservice and do not have 
    // AdminRepository, delete this autowire and the admin logic below.

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerRepo.findByUsername(username);
        if (customer != null) {
            return new User(
                    customer.getUsername(), 
                    customer.getPassword(), 
                    Collections.singleton(new SimpleGrantedAuthority("ROLE_CUSTOMER"))
            );
        }

        throw new UsernameNotFoundException("User not found: " + username);
    }
}