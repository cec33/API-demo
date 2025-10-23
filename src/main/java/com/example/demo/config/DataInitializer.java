package com.example.demo.config;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Initialisation des données des utilisateurs ---");

        // Création et insertion des utilisateurs
        userRepository.save(new User("Alice", "alice@corp.com"));
        userRepository.save(new User("Bob", "bob@corp.com"));
        userRepository.save(new User("Charlie", "charlie@corp.com"));

        System.out.println(userRepository.count() + " utilisateurs insérés.");
    }
}
