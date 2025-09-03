package com.ollama.test.person;

public record Person(
        Long id,
        String firstName,
        String lastName,
        int age,
        Gender gender,
        String nationality
) {
}
