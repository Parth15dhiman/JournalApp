package com.pd_spring.journalApp.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class EmailSenderTests {

    @Autowired
    private EmailSender emailSender ;

    @Test
    void sendEmail(){
        Assert.isTrue(emailSender.sendEmail("taxigid719@24faw.com", "greeting", "Hi how are you buddy" ), "Passed" );
    }
}
