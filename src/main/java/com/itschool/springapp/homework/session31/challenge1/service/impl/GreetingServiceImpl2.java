package com.itschool.springapp.homework.session31.challenge1.service.impl;

import com.itschool.springapp.homework.session31.challenge1.service.GreetingService;
import org.springframework.stereotype.Service;

@Service("salut")
public class GreetingServiceImpl2 implements GreetingService {
    @Override
    public String getGreeting(String name) {
        return "Salut, " + name;
    }

}
