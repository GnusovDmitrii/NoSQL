package ru.netology.nosql.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import ru.netology.nosql.model.User;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends MongoRepository<User, String> {


    List<User> findByNameIgnoreCase(String name);

    List<User> findByAgeBetween(Integer minAge, Integer maxAge);

    List<User> findByAgeGreaterThan(Integer age);

    List<User> findByAgeLessThan(Integer age);

    @Query("{ 'name' : { $regex: ?0, $options: 'i' } }")
    List<User> findByNameContainingIgnoreCase(String name);

    Boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}