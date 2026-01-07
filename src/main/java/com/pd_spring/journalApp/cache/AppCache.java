package com.pd_spring.journalApp.cache;

import com.pd_spring.journalApp.entity.JournalAppConfigEntity;
import com.pd_spring.journalApp.entity.JournalEntry;
import com.pd_spring.journalApp.repository.JournalAppConfigRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    @Autowired
    private JournalAppConfigRepository journalAppConfigRepository ;

    public Map<String, String> appCache ;

    @PostConstruct
    private void init() {
        appCache = new HashMap<>() ;
        List<JournalAppConfigEntity> all = journalAppConfigRepository.findAll();
        all.forEach( x -> appCache.put( x.getKey(), x.getValue() ) );

    }
}
