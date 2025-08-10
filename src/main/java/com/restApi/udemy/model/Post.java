package com.restApi.udemy.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;


@Entity(name="post_table")
public class Post {
	
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	private int p_id;
	private String description;
	@ManyToOne
	private User user;
	
	
	public Post() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return p_id;
	}
	public void setId(int id) {
		p_id = id;
	}
	public String getName() {
		return description;
	}
	public void setName(String name) {
		this.description = name;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Override
	public String toString() {
		return "Post [Id=" + p_id + ", description=" + description + ", user=" + user + "]";
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
