package com.pd_spring.journalApp.repository;


import com.pd_spring.journalApp.entity.JournalEntry;
import com.pd_spring.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface UserRepository extends MongoRepository<User, ObjectId > {
     User findUserByUsername( String username ) ;
     void deleteUserByUsername( String username ) ;
}
