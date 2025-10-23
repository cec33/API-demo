package com.example.demo.controller;


import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    // Injection du Service à la place du Repository
    private final UserService userService;

    @Autowired
    private UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> findAllUsers() {
        return userService.findAllUsers(); // Délégation au service
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createdUser(@RequestBody User user) {
        return userService.saveUser(user); // Délégation au service
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User userDetails) {
        // La logique de vérification et de mise à jour Reste ici, mais on s'appuie sur le Service pour la recherche
        return userService.findUserById(id)
                .map(existingUser -> {
                    existingUser.setName(userDetails.getName());
                    existingUser.setEmail(userDetails.getEmail());

                    // Utilise saveUser() du Service pour la persistance
                    return userService.saveUser(existingUser);
                })
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Utilisateur non trouvé avec l'ID : " + id
                    ));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id); // Délégation au Service
    }

}
