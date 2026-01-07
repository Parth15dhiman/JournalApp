package com.pd_spring.journalApp.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class UserRepositoryImplTests {

    @Autowired
    private UserRepositoryImpl userRepositoryImpl ;

    @Test
    public void getUserForSATest() {
        Assert.notNull( userRepositoryImpl.getUserForSA(), "passed" );
    }
}
