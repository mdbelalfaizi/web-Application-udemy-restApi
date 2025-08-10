package com.restApi.udemy.userService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

//import com.restApi.udemy.exception.UserNotFoundException;
import com.restApi.udemy.model.User;

@Component
public class UserDaoService {
	
	private static List<User> users=new ArrayList<>();
	
	static {
	    users.add(new User(1,"Md",LocalDate.now().minusYears(27)));
		users.add(new User(2,"Md Belal",LocalDate.now().minusYears(25)));
		users.add(new User(3,"Md Belal Faizi",LocalDate.now().minusYears(22)));
	}

   public List<User>findAllUsers() {
	
	  return users;
	}
    
   public User getUserById(int id) {
	 return (User) users.stream().filter(user->user.getId()==id).findFirst().orElse(null);
   }
	
   
   public User addUser(User user) {
	  boolean flag= users.add(user);
	  if(flag)
		  return user;
	  else
		  return user;
   }

}
