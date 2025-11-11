package com.vegi.cachdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CachDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CachDemoApplication.class, args);
    }

}
