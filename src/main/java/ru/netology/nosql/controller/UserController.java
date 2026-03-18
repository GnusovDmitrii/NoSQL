package ru.netology.nosql.controller;

import ru.netology.nosql.model.User;
import ru.netology.nosql.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * REST контроллер для работы с пользователями
 *
 * @RestController - обрабатывает HTTP запросы
 * @RequestMapping - базовый URL для всех методов
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        log.info("POST /api/users - создание пользователя");
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        log.info("GET /api/users - получение всех пользователей");
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable String id) {
        log.info("GET /api/users/{} - получение пользователя по ID", id);
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable String id,
                                           @Valid @RequestBody User user) {
        log.info("PUT /api/users/{} - обновление пользователя", id);
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        log.info("DELETE /api/users/{} - удаление пользователя", id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/by-name")
    public ResponseEntity<List<User>> searchUsersByName(@RequestParam String name) {
        log.info("GET /api/users/search/by-name?name={} - поиск по имени", name);
        List<User> users = userService.getUsersByName(name);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search/by-age")
    public ResponseEntity<List<User>> searchUsersByAgeRange(
            @RequestParam(required = false) Integer min,
            @RequestParam(required = false) Integer max) {

        log.info("GET /api/users/search/by-age?min={}&max={} - поиск по возрасту", min, max);

        List<User> users;
        if (min != null && max != null) {
            users = userService.getUsersByAgeRange(min, max);
        } else if (min != null) {
            users = userService.getUsersOlderThan(min);
        } else {
            users = userService.getAllUsers();
        }

        return ResponseEntity.ok(users);
    }


    @GetMapping("/check-email")
    public ResponseEntity<Boolean> checkEmailExists(@RequestParam String email) {
        log.info("GET /api/users/check-email?email={} - проверка email", email);
        boolean exists = userService.isEmailExists(email);
        return ResponseEntity.ok(exists);
    }
}