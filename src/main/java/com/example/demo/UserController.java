package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/users") // Ajout du mapping de base pour simplifier
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // NOUVELLE METHODE POST (CREATE)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Retourne 201 en cas de succès
    public User createdUser(@RequestBody User user) {
        // La magie opère : Spring désérialise le JSON dans l'objet 'user'.
        // Le .save() de JPA insère l'objet en BD et le retourne avec son ID généré.
        return userRepository.save(user);
    }

    // NOUVELLE METHODE PUT (UPDATE)
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User userDetails) {
        // 1. Récupération de l utilisateur existant (renvoie un Optional)
        return userRepository.findById(id)
                .map(existingUser -> {
                    // 2. L utilisateur existe : on applique les modifications
                    existingUser.setName(userDetails.getName());
                    existingUser.setEmail(userDetails.getEmail());

                    // 3. Sauvegarde et retour de l'utilisateur mis à jour
                    return userRepository.save(existingUser);
                })
                    // 4. L utilisateur n existe pas : on lance une exception 404
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Utilisateur non trouvé avec l'ID : " + id
                    ));
    }

    // NOUVELLE METHODE DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Retourne le code 204
    public void deleteUser(@PathVariable Long id) {
        // Option 1 (Le plus simple) : Tenter la suppression
        // deleteById() peut ne rien faire si l'ID n'existe pas, mais c'est idempotent.
        userRepository.deleteById(id);

        // Option 2 (Plus rigoureux, comme pour le PUT, si tu veux renvoyer une 404) :
        /*
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Utilisateur à supprimer non trouvé avec l'ID : " + id
            );
        }
        userRepository.deleteById(id);
        */

        // Note : On ne retourne rien (void), car le statut 204 signifie qu'il n'y a pas de contenu à afficher.

    }

}
