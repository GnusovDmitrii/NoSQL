package ru.netology.nosql.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Модель пользователя для хранения в MongoDB
 *
 * @Document - указывает, что это документ MongoDB
 * @Id - первичный ключ (автоматически генерируется MongoDB)
 */
@Data  // Lombok: генерирует геттеры, сеттеры, toString, equals, hashCode
@NoArgsConstructor  // Lombok: генерирует конструктор без параметров
@AllArgsConstructor // Lombok: генерирует конструктор со всеми параметрами
@Document(collection = "users") // Название коллекции в MongoDB
public class User {

    @Id
    private String id;  // MongoDB использует String для ID

    @NotBlank(message = "Имя обязательно для заполнения")
    private String name;

    @Email(message = "Некорректный формат email")
    @NotBlank(message = "Email обязателен для заполнения")
    @Indexed(unique = true) // Уникальный индекс в MongoDB
    private String email;

    @NotNull(message = "Возраст обязателен для заполнения")
    @Min(value = 1, message = "Возраст должен быть больше 0")
    private Integer age;
}