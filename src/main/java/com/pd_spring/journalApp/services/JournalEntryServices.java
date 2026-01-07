package com.pd_spring.journalApp.services;

import com.pd_spring.journalApp.entity.JournalEntry;
import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryServices {

    @Autowired
    private JournalEntryRepository journalEntryRepository ;
    @Autowired
    private UserServices userServices ;

    @Transactional
    public void saveEntry(JournalEntry myEntry, String username){
        JournalEntry saved = journalEntryRepository.save(myEntry);
        User user = userServices.getUserByUsername(username);
        user.getJournalEntries().add(saved) ;
        userServices.saveUser(user);
    }

    public void saveEntry(JournalEntry myEntry){
        journalEntryRepository.save(myEntry) ;
    }

    public List<JournalEntry> getAll( ){
        return journalEntryRepository.findAll() ;
    }

    public Optional<JournalEntry> getEntryById(ObjectId id ){
        return journalEntryRepository.findById(id) ;
    }

    public void deleteById(ObjectId id, String username){
        User user = userServices.getUserByUsername(username);
        Optional<JournalEntry> journalEntry = journalEntryRepository.findById(id);
        journalEntry.ifPresent(entry -> user.getJournalEntries().remove(entry));
        userServices.saveUser(user);
        journalEntryRepository.deleteById(id);
    }
}
