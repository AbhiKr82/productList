package com.example.product.controller;


import com.example.product.dto.UserDTO;
import com.example.product.entity.User;
import com.example.product.security.JWTUtil;
import com.example.product.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/register")
    public User  register(@RequestBody User user){
        return userService.createUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserDTO userDTO){


        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userDTO.getUsername(),userDTO.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        List<String> roles= authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();


        UserDetails userDetails= userService.loadUserByUsername(userDTO.getUsername());

        return jwtUtil.generateToken(userDetails.getUsername(),roles);
    }


}
