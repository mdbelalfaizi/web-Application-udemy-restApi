package com.restApi.udemy.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import java.lang.System.Logger;
import java.lang.reflect.Array;
import java.net.URI;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.restApi.udemy.model.Post;
//import com.restApi.udemy.exception.UserNotFoundException;
import com.restApi.udemy.model.User;
import com.restApi.udemy.userDao.userRepository;
import com.restApi.udemy.userService.PostJpaDaoservice;
import com.restApi.udemy.userService.UserDaoService;
import com.restApi.udemy.userService.UserJpaDaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user2")
public class UserResourcejpa {
	
	static int pk=10;
	@Autowired
	private UserJpaDaoService userJpaDaoService;
	
	@Autowired
	private PostJpaDaoservice postJpaDaoservice;
	
	@GetMapping("jpa/findAllUsers")
	public List<User> findAllUsers() {
		
	  return userJpaDaoService.findAllUsers();
	
	}
	@GetMapping("jpa/userById/{id}")
	public Optional<User> findUserById(@PathVariable int id) throws Exception {
		 
		 Optional<User> user= userJpaDaoService.getUserById(id);
		  if(user==null) 
		  { 
			  //throw new UserNotFoundException("user not exist!"+"  "+id);
			  throw new Exception("user do not exist!");
		  }
		 return user;
	
	}
	
	//Implementing HATEOAS
	
	@GetMapping("jpa/findById/{id}")
	public EntityModel<Optional<User>> findById(@PathVariable int id) throws Exception {
		System.out.println("Inside 'findUserById()' controller!");
		Optional<User> user= userJpaDaoService.getUserById(id);
		  if(user==null) 
		  { 
			  //throw new UserNotFoundException("user not exist!"+"  "+id);
			  throw new Exception("user do not exist!");
		  }
		  EntityModel<Optional<User>> entityModel=EntityModel.of(user);
		  WebMvcLinkBuilder link1=linkTo(methodOn(this.getClass()).findAllUsers());
		  WebMvcLinkBuilder link2=linkTo(this.getClass());
		  entityModel.add(link1.withRel("all-Users"));
		  entityModel.add(link2.withRel("base-uri"));
		  return entityModel;
	
	}
	
	@PostMapping("jpa/addUser")
	public ResponseEntity<Object> addUser(@Valid @RequestBody User user) {
		User savedUser= userJpaDaoService.addUser(user);
		URI location=ServletUriComponentsBuilder.fromPath("/user/findById").path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).body(savedUser);
	}
	
	@PostMapping("jpa/addedUser/{id}/post")
	public Post addPost(@PathVariable int id, @RequestBody Post post){	
		Optional<User> user=userJpaDaoService.getUserById(id);
		post.setUser(user.get());
		post.setId(pk++);
		System.out.println("POST is :"+post);
		return  postJpaDaoservice.addPost(post);
		
	}
	@GetMapping("jpa/findById/{id}/post")
	public Optional<List<Post>> getUserPosts(@PathVariable int id){
		Optional<User> users= userJpaDaoService.getPostsDetails(id);
		return Optional.ofNullable(users.get().getPosts());
		
	}

}
