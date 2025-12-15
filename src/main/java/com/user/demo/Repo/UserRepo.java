package com.user.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.user.demo.Entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
