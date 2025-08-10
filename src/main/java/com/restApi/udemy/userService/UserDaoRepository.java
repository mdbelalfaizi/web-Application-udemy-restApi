package com.restApi.udemy.userService;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.restApi.udemy.model.User;

@Repository
public interface UserDaoRepository extends JpaRepository<User,Integer>{

}
