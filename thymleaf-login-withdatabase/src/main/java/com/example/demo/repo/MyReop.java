package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.login;

public interface MyReop extends JpaRepository<login, Integer> {

    login findByUsernameAndPassword(String username, String password);

}