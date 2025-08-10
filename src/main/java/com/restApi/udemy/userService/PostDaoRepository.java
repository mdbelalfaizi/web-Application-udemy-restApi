package com.restApi.udemy.userService;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restApi.udemy.model.Post;
import com.restApi.udemy.model.User;

@Repository
public interface PostDaoRepository extends JpaRepository<Post,Integer> {

}
