package com.restApi.udemy.userService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.restApi.udemy.model.Post;

@Service
public class PostJpaDaoservice{
	
	@Autowired
	private  PostDaoRepository postDaoRepository;

	public Post addPost(Post posts) {
		
		 Post post=postDaoRepository.save(posts);
		   return post;
		
	}
	
	
	

}
