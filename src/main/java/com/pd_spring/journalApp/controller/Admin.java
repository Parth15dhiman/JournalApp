package com.pd_spring.journalApp.controller;

import com.pd_spring.journalApp.api.response.WeatherResponse;
import com.pd_spring.journalApp.entity.JournalEntry;
import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.services.JournalEntryServices;
import com.pd_spring.journalApp.services.UserServices;
import com.pd_spring.journalApp.services.WeatherServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Slf4j
public class Admin {

    @Autowired
    private UserServices userServices;
    @Autowired
    private JournalEntryServices journalEntryServices;

    @Autowired
    private WeatherServices weatherServices ;

    @GetMapping
    public List<User> getAllUsers(){
        return userServices.getAll() ;
    }
    @GetMapping("/all-Entries")
    public List<JournalEntry> getAllJournalEntries(){
        return journalEntryServices.getAll() ;
    }

    @PostMapping
    public ResponseEntity<?> createAdmin(User user){
        try {
            userServices.createAdmin(user) ;
            return new ResponseEntity<>(HttpStatus.OK) ;
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND) ;
        }
    }

    @GetMapping("/greetings")
    public ResponseEntity<?> greeting(){

        try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            WeatherResponse response = weatherServices.getWeather("Mumbai");
            Object feelslike = response.getCurrent().getFeelslike();

            if (response != null) {
                return new ResponseEntity<>(
                        "hi " + auth.getName() + " weather feels like " + feelslike, HttpStatus.OK
                );
            }
        }
        catch (Exception e){

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
