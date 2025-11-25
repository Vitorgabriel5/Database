package com.usersregister.registers.repository;

import com.usersregister.registers.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepositor extends JpaRepository<UserModel, UUID> {

    Optional<UserModel> findByEmail(String email);
}
