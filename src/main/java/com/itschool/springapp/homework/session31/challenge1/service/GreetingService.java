package com.itschool.springapp.homework.session31.challenge1.service;

import org.springframework.beans.factory.annotation.Qualifier;

@Qualifier
public interface GreetingService {
    String getGreeting(String name);
}
