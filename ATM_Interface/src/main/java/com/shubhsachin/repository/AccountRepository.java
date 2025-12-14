package com.shubhsachin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhsachin.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
	
	Account findByUserId(String userId);
	

}
