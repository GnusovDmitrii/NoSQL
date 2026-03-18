package ru.netology.nosql.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.netology.nosql.exception.UserNotFoundException;
import ru.netology.nosql.model.User;
import ru.netology.nosql.repository.UserRepository;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        log.info("Создание нового пользователя: {}", user.getEmail());

        // Проверяем, не существует ли уже пользователь с таким email
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Пользователь с email " + user.getEmail() + " уже существует");
        }

        User savedUser = userRepository.save(user);
        log.info("Пользователь создан с ID: {}", savedUser.getId());
        return savedUser;
    }

    @Override
    public User getUserById(String id) {
        log.info("Поиск пользователя по ID: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с ID " + id + " не найден"));
    }

    @Override
    public List<User> getAllUsers() {
        log.info("Получение всех пользователей");
        return userRepository.findAll();
    }

    @Override
    public User updateUser(String id, User user) {
        log.info("Обновление пользователя с ID: {}", id);

        // Проверяем, существует ли пользователь
        User existingUser = getUserById(id);

        // Обновляем поля
        existingUser.setName(user.getName());
        existingUser.setAge(user.getAge());

        // Если email изменился, проверяем уникальность
        if (!existingUser.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(user.getEmail())) {
                throw new RuntimeException("Пользователь с email " + user.getEmail() + " уже существует");
            }
            existingUser.setEmail(user.getEmail());
        }

        User updatedUser = userRepository.save(existingUser);
        log.info("Пользователь обновлен: {}", updatedUser);
        return updatedUser;
    }

    @Override
    public void leteUser(String id) {

    }

    @Override
    public void deleteUser(String id) {
        log.info("Удаление пользователя с ID: {}", id);

        // Проверяем, существует ли пользователь
        User user = getUserById(id);

        userRepository.deleteById(id);
        log.info("Пользователь с ID {} удален", id);
    }

    @Override
    public List<User> getUsersByName(String name) {
        log.info("Поиск пользователей по имени: {}", name);
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<User> getUsersByAgeRange(Integer minAge, Integer maxAge) {
        log.info("Поиск пользователей в возрасте от {} до {}", minAge, maxAge);
        return userRepository.findByAgeBetween(minAge, maxAge);
    }

    @Override
    public List<User> getUsersOlderThan(Integer age) {
        log.info("Поиск пользователей старше {}", age);
        return userRepository.findByAgeGreaterThan(age);
    }

    @Override
    public boolean isEmailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}