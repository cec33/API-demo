package com.example.demo;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> getAllUsers();

    User saveUser(User user);

    Optional<User> findUserById(Long id); // On garde l'Optional dans le service

    void deleteUser(Long id);

    // Note : On ne met pas ici la méthode updateUser, on la gérera dans le contrôleur via saveUser
    // ou une méthode spécifique qui contient la logique complète (voir implémentation).

}
