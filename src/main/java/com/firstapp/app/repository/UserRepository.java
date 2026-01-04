package com.firstapp.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstapp.app.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
