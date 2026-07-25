package com.example.demo.SeviceImpl;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.model.Users;
import com.example.demo.repo.UsersRepository;
import com.example.demo.service.UsersService;
@Service
public class UsersServiceImpl implements UsersService {

	
	@Autowired
	private UsersRepository userRepository;
	
	//all methods
	
	
	@Override
//register user	
	public Users registerUser(Users user)
	
	{
		if(userRepository.existsByEmail(user.getEmail()))
		{
			throw new RuntimeException("email Already exists");
		}
		if(userRepository.existsByPhone(user.getPhone()))
		{
			throw new RuntimeException("phone Already exists");
		}
		return userRepository.save(user);
	}
//Login a user
	@Override
	public Users loginUser(String email, String password) {
		// TODO Auto-generated method stub
		Optional<Users> optionalUser= userRepository.findByEmail(email);
		
		if(optionalUser.isEmpty())
		{
			throw new RuntimeException("user not found");
			
		}
		Users user=optionalUser.get();
		if(!user.getPassword().equals(password))
		{
			throw new RuntimeException("Invalid Password");
		}
		return user;
	}
	
//get user by id
	@Override
	public Users getUserById(Long userId) {
		// TODO Auto-generated method stub
		
		return userRepository.findById(userId).orElseThrow(()-> new RuntimeException("user not found"));
		
		
		
	}
//get all users
	@Override
	public List<Users> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}
// update user
	@Override
	public Users updateUser(Long userId, Users user) {
		// TODO Auto-generated method stub
		
		Users existingUser= userRepository.findById(userId).orElseThrow(()->new RuntimeException("user not found"));
		existingUser.setFirstName(user.getFirstName());
		existingUser.setLastName(user.getLastName());
		existingUser.setEmail(user.getEmail());
		existingUser.setPhone(user.getPhone());
		existingUser.setPassword(user.getPassword());
		existingUser.setAddress(user.getAddress());
		
		return userRepository.save(existingUser);
	}
//delete user
	@Override
	public void deleteUser(Long userId) {
		// TODO Auto-generated method stub
		
		
			// TODO Auto-generated method stub
			
		  Users user = userRepository.findById(userId)
		            .orElseThrow(() -> new RuntimeException("User Not Found"));

		    userRepository.delete(user);
			
			
		}
		
	
//user by email
	@Override
	public Users getUserByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
//user by phone
	@Override
	public Users getUserByPhone(String phone) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public long getUserCount() {
		// TODO Auto-generated method stub
		return userRepository.count();
	}
	 
}
