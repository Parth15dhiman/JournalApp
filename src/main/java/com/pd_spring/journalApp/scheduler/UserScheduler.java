package com.pd_spring.journalApp.scheduler;

import com.pd_spring.journalApp.emuns.Sentiment;
import com.pd_spring.journalApp.entity.User;
import com.pd_spring.journalApp.repository.UserRepositoryImpl;
import com.pd_spring.journalApp.services.EmailSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class UserScheduler {

    @Autowired
    private UserRepositoryImpl userRepository ;

    @Autowired
    private EmailSender emailSender ;

    @Scheduled( cron = "0 0 9 * * SUN" )
    public boolean fetchUsersAndSendSaMail(){

        try{

            List<User> users = userRepository.getUserForSA();

            for( User user : users ){

                Sentiment maxSentiment = null ;
                int maxSentimentCount = 0 ;
                Map<Sentiment, Integer> mp = new HashMap<>() ;

                List<Sentiment> sentiments = user.getJournalEntries().stream().filter(
                        x -> x.getLocalDateTime().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))
                ).map(x -> x.getSentiment()).toList();

                for( Sentiment sentiment : sentiments) {

                    if( sentiment != null ){
                        mp.put( sentiment , mp.getOrDefault(sentiment , 0) + 1 ) ;
                        if( mp.get(sentiment) > maxSentimentCount ){
                            maxSentimentCount = mp.get(sentiment) ;
                            maxSentiment = sentiment ;
                        }
                    }
                }

                if(maxSentiment != null ){
                    emailSender.sendEmail(user.getEmail(), "Your weekly Sentiment", maxSentiment.toString() ) ;
                }

            }
            return true ;
        } catch (Exception e){
            log.error("failed sending weekly secheduled sentiment email", e);
            return false ;
        }



    }

}
