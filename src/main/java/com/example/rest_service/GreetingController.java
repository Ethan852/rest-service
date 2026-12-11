package com.example.rest_service;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name){
        return new Greeting(counter.incrementAndGet(), name);
    }

    @GetMapping("/japGreeting")
    public JapGreeting japGreeting(
            @RequestParam(defaultValue = "World") String name,
            @RequestParam(defaultValue = "high") String order){
        return new JapGreeting(counter.incrementAndGet(), name, order);
    }

    @GetMapping("/gerGreeting")
    public GerGreeting gerGreeting(
            @RequestParam(defaultValue = "World") String name,
            @RequestParam(defaultValue = "male") String gender){
        return new GerGreeting(counter.incrementAndGet(), name, gender);
    }

    @GetMapping("/itaGreeting")
    public ItaGreeting itaGreeting(
            @RequestParam(defaultValue = "true") boolean gender){
        return new ItaGreeting(counter.incrementAndGet(),gender);
    }




}
