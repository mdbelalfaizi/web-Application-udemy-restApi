package com.restApi.udemy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.restApi.udemy.model.Person1;
import com.restApi.udemy.model.Person2;
import com.restApi.udemy.model.Name;

@Controller
@ResponseBody
public class PersonController {
	
	
	// URI Versioning change in URI in between the URI
	@GetMapping("/v1/person")
	public Person1 resource_versioning1() {
		return new Person1("Md Belal");
	}
	
	@GetMapping("/v2/person")
	public Person2 resource_versioning2() {
		return new Person2(new Name("Md","Belal"));
	}
	
	//Param Versioning ---change in at the end of URI
	@GetMapping(path = "/person" ,params = "version=1")
	public Person1 param_versioning1(/* @RequestParam("version") int i */) {
		//System.out.println("print data:"+i);
		return new Person1("Md Belal");
	}
	
	@GetMapping(path="/person",params = "version=2")
	public Person2 param_versioning2() {
		return new Person2(new Name("Md","Belal"));
	}
	
	//Header versioning  make a change in Request header
	@GetMapping(path="/person",headers = "X-API-VERSION=1")
	public Person1 header_versioning1() {
		return new Person1("Md Belal");
	}
	
	@GetMapping(path="/person",headers = "X-API-VERSION=2")
	public Person2 header_versioning2() {
		return new Person2(new Name("Md","Belal"));
	}
	
	// Media Type Versioning
	@GetMapping(path="/person",produces= "application/vnd.myapi.v1+json")
	public Person1 media_versioning1() {
		return new Person1("Md Belal");
	}
	
	@GetMapping(path="/person",produces = "application/xml",consumes = "application/xml")
	public Person2 media_versioning2() {
		return new Person2(new Name("Md","Belal"));
	}

}
