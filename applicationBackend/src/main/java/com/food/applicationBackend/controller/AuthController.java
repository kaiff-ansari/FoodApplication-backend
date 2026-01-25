package com.food.applicationBackend.controller;

import com.food.applicationBackend.models.AppRole;
import com.food.applicationBackend.models.Role;
import com.food.applicationBackend.models.User;
import com.food.applicationBackend.repository.RoleRepository;
import com.food.applicationBackend.repository.UserRepository;
import com.food.applicationBackend.security.jwt.JwtUtils;
import com.food.applicationBackend.security.request.LoginRequest;
import com.food.applicationBackend.security.request.SignupRequest;
import com.food.applicationBackend.security.response.LoginResponse;
import com.food.applicationBackend.security.response.MessageResponse;
import com.food.applicationBackend.security.service.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


   @Autowired
   private JwtUtils jwtUtils;

   @Autowired
   private AuthenticationManager authenticationManager;

   @Autowired
   private PasswordEncoder passwordEncoder;

   @Autowired
   private UserRepository userRepository;

   @Autowired
   private RoleRepository roleRepository;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticationUser(@RequestBody LoginRequest loginRequest){

        Authentication authentication;

        try{

            authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
        }catch (AuthenticationException exception){
            Map<String, Object> map = new HashMap<>();
            map.put("message","Bad credentials");
            map.put("status",false);
            return new ResponseEntity<Object>(map, HttpStatus.NOT_FOUND);
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        String jwtToken = jwtUtils.generateTokenFromUsername(userDetails);

        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());


        LoginResponse response = new LoginResponse(userDetails.getId(), userDetails.getUsername(), roles,jwtToken);

        return new ResponseEntity<>(response,HttpStatus.OK);

    }


    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signupRequest){


        if (userRepository.existsByUserName(signupRequest.getUsername())){

            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: username is already exists!"));
        }

        if (userRepository.existsByEmail(signupRequest.getUsername())){

            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: email is already exists!"));
        }

        User user = new User(
                signupRequest.getUsername(),
                signupRequest.getEmail(),
                passwordEncoder.encode(signupRequest.getPassword())
        );

        Set<String> strRoles = signupRequest.getRole();
        Set<Role> roles = new HashSet<>();

        if(strRoles == null){
            Role userRole = roleRepository.findByRoleName(AppRole.ROLE_USER)
                    .orElseThrow(()-> new RuntimeException("Error: Role is not found "));
            roles.add(userRole);
        } else {
            strRoles.forEach( role -> {
                switch (role){
                    case "admin":
                        Role adminRole = roleRepository.findByRoleName(AppRole.ROLE_ADMIN)
                                .orElseThrow(()-> new RuntimeException("Error: Role is not found "));
                        roles.add(adminRole);
                        break;


                    default:
                        Role userRole = roleRepository.findByRoleName(AppRole.ROLE_USER)
                                .orElseThrow(()-> new RuntimeException("Error: Role is not found "));
                        roles.add(userRole);
                }
            });
        }

        user.setRoles(roles);
        userRepository.save(user);
        return ResponseEntity.ok(new MessageResponse("User registered successfully "));

    }



    @GetMapping("/user")
    public ResponseEntity<?> getUserDetails(Authentication authentication){

       UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

       List<String> roles = userDetails.getAuthorities().stream()
               .map(item -> item.getAuthority())
               .collect(Collectors.toList());

       LoginResponse response = new LoginResponse(userDetails.getId(), userDetails.getUsername(), roles);
       return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logout successful");
    }



}
