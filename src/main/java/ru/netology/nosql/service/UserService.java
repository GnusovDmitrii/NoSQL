package ru.netology.nosql.service;

import ru.netology.nosql.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    User getUserById(String id);

    List<User> getAllUsers();

    User updateUser(String id, User user);

    void leteUser(String id);

    void deleteUser(String id);

    List<User> getUsersByName(String name);

    List<User> getUsersByAgeRange(Integer minAge, Integer maxAge);

    List<User> getUsersOlderThan(Integer age);

    boolean isEmailExists(String email);
}