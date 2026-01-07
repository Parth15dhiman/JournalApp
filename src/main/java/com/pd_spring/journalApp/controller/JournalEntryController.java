package com.pd_spring.journalApp.controller;

import com.pd_spring.journalApp.entity.JournalEntry;
import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.services.JournalEntryServices;
import com.pd_spring.journalApp.services.UserServices;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryServices journalEntryServices ;

    @Autowired
    private UserServices userServices ;

    @GetMapping()
    public ResponseEntity<?> getAllJournalEntriesByUser() {

        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userServices.getUserByUsername(username);
            List<JournalEntry> all = user.getJournalEntries() ;
            return new ResponseEntity<>(all, HttpStatus.OK) ;
        } catch (Exception e) {
            return new ResponseEntity<>( "Unauthorised or invalid credentials", HttpStatus.NOT_FOUND) ;
        }
    }

    @PostMapping()
    public ResponseEntity<?> createEntryByUser(@RequestBody JournalEntry myEntry) {

        myEntry.setLocalDateTime( LocalDateTime.now() ) ;
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            journalEntryServices.saveEntry( myEntry, username );
            return new ResponseEntity<>(HttpStatus.OK) ;
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<?> getJournalEntryById( @PathVariable ObjectId myId ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userServices.getUserByUsername(username) ;
        boolean isPresent = false ;
        JournalEntry myEntry = null ;
        for( JournalEntry entry : user.getJournalEntries()){
            if( entry.getId().equals(myId) ) {
                isPresent = true ;
                myEntry = entry ;
                break ;
            }
        }
        if(isPresent) {
            return new ResponseEntity<>( myEntry , HttpStatus.OK ) ;
        }
        return new ResponseEntity<>( HttpStatus.NOT_FOUND ) ;
    }

    @PutMapping("/id/{myId}")
    public ResponseEntity<?> updateJournalEntryById(@PathVariable ObjectId myId , @RequestBody JournalEntry entry){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userServices.getUserByUsername(username) ;
        Optional<JournalEntry> found = user.getJournalEntries().stream()
                .filter(x -> x.getId().equals(myId))
                .findFirst();

        if(found.isPresent()) {
            JournalEntry old = found.get() ;
            if( entry.getContent() != null && !entry.getContent().isEmpty() ) {
                old.setContent(entry.getContent()) ;
            }
            if( entry.getTitle() != null && !entry.getTitle().isEmpty() ) {
                old.setTitle(entry.getTitle());
            }
            old.setLocalDateTime(LocalDateTime.now());
            journalEntryServices.saveEntry(old);
            return new ResponseEntity<>( old, HttpStatus.OK) ;
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND) ;
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userServices.getUserByUsername(username);

        Optional<JournalEntry> found = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).findFirst();

        if( found.isPresent() ){
            journalEntryServices.deleteById(myId, username) ;
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND) ;
    }
}
