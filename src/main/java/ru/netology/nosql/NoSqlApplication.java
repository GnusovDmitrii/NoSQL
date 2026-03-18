package ru.netology.nosql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NoSqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(NoSqlApplication.class, args);
        System.out.println("==========================================");
        System.out.println("Приложение успешно запущено!");
        System.out.println("Подключение к MongoDB: localhost:27017/userdb");
        System.out.println("REST API доступен по адресу: http://localhost:8080/api/users");
        System.out.println("==========================================");
    }
}