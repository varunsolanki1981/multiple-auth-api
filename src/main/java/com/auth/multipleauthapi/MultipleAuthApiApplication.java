package com.auth.multipleauthapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.auth.multipleauthapi.config.AppProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class MultipleAuthApiApplication {

    public static void main(String[] args) {
    	//System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(MultipleAuthApiApplication.class, args);
    }

}
