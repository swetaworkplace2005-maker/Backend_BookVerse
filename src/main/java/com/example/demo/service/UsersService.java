package com.example.demo.service;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import com.example.demo.model.Users;

public interface UsersService {

    Users registerUser(Users user);

    Users loginUser(String email, String password);

    Users getUserById(Long userId);

    List<Users> getAllUsers();

    Users updateUser(Long userId, Users user);

    void deleteUser(Long userId);

    Users getUserByEmail(String email);
    
    Users getUserByPhone(String phone);

	long getUserCount();

	
}
