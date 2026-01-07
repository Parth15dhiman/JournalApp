package com.pd_spring.journalApp.services;

import com.pd_spring.journalApp.api.response.WeatherResponse;
import com.pd_spring.journalApp.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherServices {

    @Value("${weather_api.key}")
    private String apiKey ;

    @Autowired
    private AppCache appCache ;

    @Autowired
    private RedisService redisService ;

    @Autowired
    private RestTemplate restTemplate  ;

    public WeatherResponse getWeather(String city){

        WeatherResponse weatherResponse = redisService.get("weather_of_" + city, WeatherResponse.class);

        if( weatherResponse != null ){
            return weatherResponse ;
        }

        String finalApi = appCache.appCache.get("weather_api").replace("<apiKey>", apiKey).replace("<city>" , city);
        ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalApi, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse body = response.getBody() ;
        if( body != null )
            redisService.set("weather_of_" + city , body, 10L) ;

        return body ;
    }

}
