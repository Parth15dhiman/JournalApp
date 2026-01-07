package com.pd_spring.journalApp.repository;

import com.pd_spring.journalApp.entity.JournalAppConfigEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

public interface JournalAppConfigRepository extends MongoRepository<JournalAppConfigEntity, ObjectId> {
}
