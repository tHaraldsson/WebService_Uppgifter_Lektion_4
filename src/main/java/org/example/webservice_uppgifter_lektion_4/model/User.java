package org.example.webservice_uppgifter_lektion_4.model;

public record User(
        int id,
        String username,
        String password,
        boolean isEnabled
) {}
