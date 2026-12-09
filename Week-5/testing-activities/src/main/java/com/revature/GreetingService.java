package com.revature;

public class GreetingService {

    private final NameRepository repository;

    public GreetingService(NameRepository repository) {
        this.repository = repository;
    }

    public String greet(String name) {
        String greeting = repository.findGreeting(name);
        return greeting != null ? greeting : "Hello, " + name + "!";
    }
}
