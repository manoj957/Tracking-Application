package com.project.tracking.repository;

import com.project.tracking.entity.Users;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, UUID> {

  Optional<Users> findByFirstName(String firstName);
}
