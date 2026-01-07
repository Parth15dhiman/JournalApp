package com.pd_spring.journalApp.controller;

import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.repository.UserRepositoryImpl;
import com.pd_spring.journalApp.services.JournalEntryServices;
import com.pd_spring.journalApp.services.UserDetailsServiceImpl;
import com.pd_spring.journalApp.services.UserServices;
import com.pd_spring.journalApp.utilis.JwtUtils;
import io.jsonwebtoken.Jwt;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserServices userServices ;
    @Autowired
    private JournalEntryServices journalEntryServices ;
    @Autowired
    private AuthenticationManager authenticationManager ;
    @Autowired
    private UserDetailsServiceImpl userDetailsService ;

    @Autowired
    private JwtUtils jwtUtils ;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user ) {
        try{
            userServices.saveNewUser(user);
            return new ResponseEntity<>(HttpStatus.OK) ;
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
            String jwt = jwtUtils.generateToken(userDetails.getUsername());
            return  new ResponseEntity<>(jwt, HttpStatus.OK ) ;

        }catch (Exception e){
            log.error("Exception occurred while creating authentication token ", e);
            return new ResponseEntity<>("Incorrect username or paasword", HttpStatus.BAD_REQUEST) ;
        }

    }

    @GetMapping("/heath-check")
    public String healthCheck() {
        return "Okay" ;
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<?> getUserById( @PathVariable ObjectId myId ){

        Optional<User> user = userServices.getUserById(myId) ;
        if( user != null ) {
            return new ResponseEntity<>( user, HttpStatus.OK ) ;
        }
        return new ResponseEntity<>( HttpStatus.NOT_FOUND ) ;
    }
}
