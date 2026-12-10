package com.example.rest_service;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
