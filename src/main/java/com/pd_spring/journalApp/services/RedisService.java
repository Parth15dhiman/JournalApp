package com.pd_spring.journalApp.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {

    @Autowired
    private RedisTemplate redisTemplate ;

    public <T> T get( String key, Class<T> entityClass ){
        try {
            Object o = redisTemplate.opsForValue().get(key);
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(o.toString(), entityClass);
        } catch (Exception e){
            log.error("Error in getting " + key + " from redis" , e );
            return null ;
        }
    }

    public void set(String key, Object o, long ttl ){    // ttl --> total time life ( of this K, V pair in redis )
        ObjectMapper mapper = new ObjectMapper();
        try {
            redisTemplate.opsForValue().set(key, mapper.writeValueAsString(o), ttl, TimeUnit.DAYS );

            // if ttl = -1  ==> lifetime expiry
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
