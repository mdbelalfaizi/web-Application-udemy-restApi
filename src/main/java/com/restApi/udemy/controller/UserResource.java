package com.restApi.udemy.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import java.lang.System.Logger;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.restApi.udemy.exception.UserNotFoundException;
//import com.restApi.udemy.exception.UserNotFoundException;
import com.restApi.udemy.model.User;
import com.restApi.udemy.userService.UserDaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")

public class UserResource {
	
	@Autowired
	private UserDaoService userDaoService;
	
	private MessageSource messageSource;
	
	
	@Autowired
	public UserResource(MessageSource messageSource) {
		super();
		this.messageSource = messageSource;
	}
	@GetMapping("/findAllUsers")
	public List<User> findAllUsers() {
		
		return userDaoService.findAllUsers();
	}
	@GetMapping("/userById/{id}")
	public User findUserById(@PathVariable int id) throws Exception {
		System.out.println("Inside 'findUserById()' controller!");
		User user= userDaoService.getUserById(id);
		  if(user==null) 
		  { 
			  throw new UserNotFoundException("user not exist!"+"  "+id);
			  //throw new Exception("user do not exist!");
		  }
		 return user;		 
	
	}
	
	//Implementing Hateoas
	@GetMapping("/findById/{id}")
	public EntityModel<User> findById(@PathVariable int id) throws Exception {
		System.out.println("Inside 'findUserById()' controller!");
		User user= userDaoService.getUserById(id);
		  if(user==null) 
		  { 
			  throw new UserNotFoundException("user not exist!"+"  "+id);
			  //throw new Exception("user do not exist!");
		  }
		  EntityModel<User> entityModel=EntityModel.of(user);
		  WebMvcLinkBuilder link1=linkTo(methodOn(this.getClass()).findAllUsers());
		  WebMvcLinkBuilder link2=linkTo(this.getClass());
		//  WebMvcLinkBuilder link3=linkTo();
		  entityModel.add(link1.withRel("all-Users"));
		  entityModel.add(link2.withRel("base-uri"));
		//  entityModel.add(link3.withRel("add-user"));
		  return entityModel;
	
	}
	@PostMapping("/addUser")
	
	public ResponseEntity<Object> addUser(@Validated @RequestBody User user) {
		User savedUser= userDaoService.addUser(user);
		URI location=ServletUriComponentsBuilder.fromPath("/user/findById").path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).body(savedUser);
	}
}

	
