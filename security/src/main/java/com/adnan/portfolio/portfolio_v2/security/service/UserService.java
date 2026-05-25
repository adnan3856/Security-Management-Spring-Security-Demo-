package com.adnan.portfolio.portfolio_v2.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.adnan.portfolio.portfolio_v2.security.entity.Users;
import com.adnan.portfolio.portfolio_v2.security.repository.UserRepository;

@Service
public class UserService {
    
    private final JWTService JWTService;
    @Autowired
    public UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    public UserService(UserRepository userRepository, JWTService JWTService) {
        this.userRepository = userRepository;
        this.JWTService = JWTService;
    }

    public Users saveUser(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String login(Users user) {
       Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
       
        if(authentication.isAuthenticated())
            return JWTService.generateToken(user.getUsername()) ;

        return "Fail";
    }
}
