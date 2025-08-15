
package com.example.doctor_appointment_backend.config;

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
                registry.addMapping("/**") // all endpoints
                        // your frontend dev origins (include both localhost and 127.0.0.1)
                        .allowedOrigins("http://localhost:5173", "http://127.0.0.1:5173")
                        // methods you use
                        .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                        // headers React/axios may send
                        .allowedHeaders("*")
                        // headers you might want to read from responses
                        .exposedHeaders("Location")
                        // set to true only if you’ll use cookies/Authorization header with credentials
                        .allowCredentials(false)
                        // how long (seconds) the preflight can be cached by the browser
                        .maxAge(3600);
            }
        };
    }
}
