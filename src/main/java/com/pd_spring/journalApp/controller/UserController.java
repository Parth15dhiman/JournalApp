package com.pd_spring.journalApp.controller;

import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.services.UserServices;
import com.pd_spring.journalApp.services.WeatherServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserServices userServices ;

    @Autowired
    private WeatherServices weatherServices ;

    @PutMapping()
    public ResponseEntity<?> updateUser( @RequestBody User user ){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;

        String username = authentication.getName() ;
        User userInDB = userServices.getUserByUsername(username);

        userInDB.setUsername(user.getUsername()) ;
        userInDB.setPassword( user.getPassword() );
        userServices.saveNewUser(userInDB) ;
        return new ResponseEntity<>(HttpStatus.OK) ;
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;

        String username = authentication.getName() ;
        userServices.deleteByUsername( username );

        return new ResponseEntity<>(HttpStatus.OK) ;
    }

}
