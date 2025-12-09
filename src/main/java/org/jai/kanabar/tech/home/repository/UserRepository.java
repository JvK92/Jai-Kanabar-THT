package org.jai.kanabar.tech.home.repository;

import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

    // Finds a user by their email (useful to prevent duplicates)
    Optional<UserEntity> findByEmail(String email);

    // Checks if an email exists (more efficient than fetching the whole object)
    boolean existsByEmail(String email);
}