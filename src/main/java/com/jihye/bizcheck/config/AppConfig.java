package com.jihye.bizcheck.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    //RestTemplate 객체 하나 만들어서 관리
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
