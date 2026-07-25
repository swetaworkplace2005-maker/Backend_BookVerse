package com.example.demo.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Users;
import com.example.demo.service.UsersService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/users")

public class UserController {

	
	@Autowired 
	private UsersService userService;
	
	//register user
	
	@PostMapping("/register")
	public Users register (@RequestBody Users user)
	{
		return userService.registerUser(user);
	}
	
	//login User
	@PostMapping("/login")
	public Users loginUser(@RequestBody Users user, HttpSession session) {

	    Users loggedInUser = userService.loginUser(
	            user.getEmail(),
	            user.getPassword());

	    // Store user in session
	    session.setAttribute("loggedInUser", loggedInUser);

	    return loggedInUser;
	}
	//Get user by id
	@GetMapping("/{id}")
	
	public Users getUserById(@PathVariable long id)
	{
		return userService.getUserById(id);
	}
	
    @GetMapping("/all")
    public List<Users> getAllUsers()
    {
    	return userService.getAllUsers();
    }
    
    @PutMapping("/update/{id}")
    public Users updateUser(@PathVariable Long id,@RequestBody Users user)
    {
    	 return userService.updateUser(id, user);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User Deleted Successfully";
    }
    // Get User By Email
    @GetMapping("/email/{email}")
    public Users getUserByEmail(@PathVariable String email) {

        return userService.getUserByEmail(email);
    }

    // Get User By Phone
    @GetMapping("/phone/{phone}")
    public Users getUserByPhone(@PathVariable String phone) {

        return userService.getUserByPhone(phone);
    }
    @PostMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "Logout Successful";
    }
    
    @GetMapping("/count")
    public long getUserCount() {
        return userService.getUserCount();
    }
}

