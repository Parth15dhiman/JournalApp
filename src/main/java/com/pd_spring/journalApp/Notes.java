package com.pd_spring.journalApp;


import jakarta.annotation.PostConstruct;

public class Notes {

    /*

    click double shift to search and read documention

    test code -> Junit( unit testing ] testing is done in src.test mein .

    Mockito -> used for mocking things like database , function etc

    @Slf4j

    @Service annotation used on service class , in place of @Component . does the same function as @Component
    it is just for readability .

    @Sonar Lint [ plugin ] - > to check for bugs , duplication or quality of code etc.. & give warning on recomendation or possible bugs

    @Value( " ${ name_saved_inside_application.properties} ")

    @PostConstruct [jese hi class call hogi automatically @PostConstruct wala function call ho jaega]
    -> The PostConstruct annotation is used on a method that needs to be executed after
    dependency injection is done to perform any initialization. This method must be invoked before the class
    is put into service.

    MongoTemplate -> khud se DB ke liye manual queries bna skte hai , ye help krta hai mongo database
    se interact krne ke liye .

    Query --> help in making manual query according to our will and is given to mongoTemplate instance as query .
    Criteria --> query bnane me help krta hai , query ke andr jata hai.

    Smtp , JavaMailSender --> help krta hai application se email send krne me.
            [ some dependiences and properties in application.yml me add krte hai ]

    @Scheduled( cron = "perodic time is given) ) --> Runs method by using Scheduling

    ObjectMapper --> convert a object to another object

    Redis --> for caching

    Kafka -->

    Jwt Authentication --> stateless {interview questions}

    Swagger --> for OpenApi Specification --> automatically create documentation for apis in the web application

    O Auth 2 --> Open Authorisation 2 --> like sign in with google etc.
                    should know the flow

     */

}
