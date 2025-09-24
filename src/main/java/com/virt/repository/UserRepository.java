package com.virt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.virt.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	

}
