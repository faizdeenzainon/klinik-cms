// src/main/java/com/yourproject/config/WebConfig.java
package com.khalifa.clinic.common.config; // ikut package kau

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // semua endpoint
                        .allowedOrigins("https://characterized-pal-managers-difficulties.trycloudflare.com") // ubah nanti ke domain sebenar ".allowedOrigins("https://app.klinikkhalifa.my")"
                        .allowedMethods("*") // GET, POST, PUT, DELETE dll
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}
