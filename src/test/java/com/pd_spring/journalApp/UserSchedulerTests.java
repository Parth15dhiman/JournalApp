package com.pd_spring.journalApp;

import com.pd_spring.journalApp.scheduler.UserScheduler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class UserSchedulerTests {

    @Autowired
    private UserScheduler userScheduler ;

    @Test
    public void fetchUsersAndSendSaEmail(){
        Assert.isTrue( userScheduler.fetchUsersAndSendSaMail(), "Passed");
    }
}
