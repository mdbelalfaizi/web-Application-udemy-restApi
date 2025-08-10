package com.restApi.udemy.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.restApi.udemy.model.SomeBean;
import com.restApi.udemy.model.User;

@RestController
public class FilteringController {
	
	@GetMapping("/some-bean")
	public MappingJacksonValue getBean() {
		//EntityModel<SomeBean> entityModel= EntityModel.of(new SomeBean("value1", "value2", "value3"));
		// WebMvcLinkBuilder link1=linkTo(methodOn(this.getClass()).getBeans()); 
		// entityModel.add(link1.withRel("rest-resource"));
		// return entityModel;
		SomeBean bean=new SomeBean("value1", "value2", "value3");
		MappingJacksonValue mappingJacksonValue=new MappingJacksonValue(bean);
		SimpleBeanPropertyFilter simpleBeanPropertyFilter=SimpleBeanPropertyFilter.filterOutAllExcept("field1,field2");
		FilterProvider filterProvider=new SimpleFilterProvider().addFilter("somebean", simpleBeanPropertyFilter);
		mappingJacksonValue.setFilters(filterProvider);
		 return mappingJacksonValue;
	}
	
	@GetMapping("/list-bean")
	public MappingJacksonValue getBeans() {
		
		List<SomeBean> beans=Arrays.asList(new SomeBean("V1", "V2", "V3"),new SomeBean("V4", "V5", "V6")); 
		MappingJacksonValue mappingJacksonValue=new MappingJacksonValue(beans);
		SimpleBeanPropertyFilter simpleBeanPropertyFilter=SimpleBeanPropertyFilter.filterOutAllExcept("field1,field2");
		FilterProvider filterProvider=new SimpleFilterProvider().addFilter("somebean", simpleBeanPropertyFilter);
		mappingJacksonValue.setFilters(filterProvider);
		 return mappingJacksonValue;
	}

}
