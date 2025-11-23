package com.itschool.springapp.homework.session31.challenge1.controller;

import com.itschool.springapp.homework.session31.challenge1.service.GreetingService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SalutGreetingController {
    private final GreetingService greetingService;
    public SalutGreetingController(@Qualifier("Salut") GreetingService greetingService) {
        this.greetingService = greetingService;
    }
    @GetMapping("/greet-salut/{name}")
    public String greet(@PathVariable String name){
        return greetingService.getGreeting(name);
    }
}
