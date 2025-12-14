package com.shubhsachin.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entites.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
   
}
