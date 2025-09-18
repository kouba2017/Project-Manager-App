package com.kouba.manager.services;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.kouba.manager.models.LoginUser;
import com.kouba.manager.models.Project;
import com.kouba.manager.models.User;
import com.kouba.manager.repositories.UserRepo;



@Service
public class UserServices {
	@Autowired
	private UserRepo userRepo;
	
	public User register(User newUser, BindingResult result) {
		//Registration Validation:
		//2 checkins:
		//- The user in the database by Email
		Optional<User> optionalUser=userRepo.findByEmail(newUser.getEmail());
		// If the email is present, reject:
		if(optionalUser.isPresent()) {
			result.rejectValue("email", "unique", "This email is already registered");
		}
		//Reject if password is not accepted
		if(!newUser.getPassword().equals(newUser.getConfirm())) {
			result.rejectValue("confirm", "matches", "This password doesn't match confirm password");
		}
		if(result.hasErrors()) {
			return null;
		}
		String hashed = BCrypt.hashpw(newUser.getPassword(), BCrypt.gensalt());
		newUser.setPassword(hashed);
		
		return userRepo.save(newUser);
	}
	
	public User login(LoginUser newLogin, BindingResult result) {
		Optional<User> optionalUser=userRepo.findByEmail(newLogin.getEmail());
		if(optionalUser.isEmpty()) {
			result.rejectValue("email", "unique","This email is not registered");
			return null;//if user doesn't exist => no user to get => we leave the method
		}
		User user=optionalUser.get();
		if(!BCrypt.checkpw(newLogin.getPassword(), user.getPassword())) {
		    result.rejectValue("password", "Matches", "Invalid Password!");
		}
		
		if(result.hasErrors()) {
			return null;
		}
		return user;
	}

	public User findUser(Long id) {
	     Optional<User> optionalUser = userRepo.findById(id);
	     if(optionalUser.isPresent()) {
	         return optionalUser.get();
	     } else {
	         return null;
	     }
	 }
	public boolean userExist(User user, Project project) {
		return userRepo.findAllByProjectList(project).contains(user);
	}
}
