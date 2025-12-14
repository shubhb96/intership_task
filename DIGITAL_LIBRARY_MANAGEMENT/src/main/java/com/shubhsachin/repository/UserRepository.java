package com.shubhsachin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	

}
