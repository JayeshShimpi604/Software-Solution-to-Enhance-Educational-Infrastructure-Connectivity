package com.educonnect.repository;

import com.educonnect.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // used by login logic
    User findByUsername(String username);

    // optional convenience
    User findByEmail(String email);
}
