package com.dosw.Sportlife.persistence;

import com.dosw.Sportlife.core.models.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
