package com.restApi.udemy.userService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.restApi.udemy.model.Post;
//import com.restApi.udemy.exception.UserNotFoundException;
import com.restApi.udemy.model.User;

@Component
public class UserJpaDaoService {
	
	@Autowired
	private UserDaoRepository userDaoRepository;
	

   public List<User>findAllUsers() {
	  return userDaoRepository.findAll();
	}
    
   public Optional<User> getUserById(int id) {
	 return userDaoRepository.findById(id);
   }
	
   
   public User addUser(User user) {
	 return userDaoRepository.save(user);
   }

public Optional<User> getPostsDetails(int id) {
	
	return userDaoRepository.findById(id);
	
}

}
