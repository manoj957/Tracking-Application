package com.project.tracking.service.impl;

import com.project.tracking.entity.Users;
import com.project.tracking.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

@Component
public class TestInsertRunner implements CommandLineRunner {
    private final UsersRepository usersRepository;

    public TestInsertRunner(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public void run(String... args) {
        Users user = Users.builder()
                .id(UUID.randomUUID())
                .firstName("Test")
                .lastName("User")
                .email("test@example.com")
                .passwordHash("hashedpassword")
                .active(true)
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .build();

//        usersRepository.save(user);
//        usersRepository.flush();
        System.out.println("Inserted user: " + user.getId());
    }
}

