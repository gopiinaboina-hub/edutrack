package com.eduTrack.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eduTrack.model.UsersBO;

public interface UserRepository extends JpaRepository<UsersBO, Long> {
	  Optional<UsersBO> findByUserName(String userName);
}