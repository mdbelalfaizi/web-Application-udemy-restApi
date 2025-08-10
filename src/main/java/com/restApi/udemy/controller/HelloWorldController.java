package com.restApi.udemy.controller;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.restApi.udemy.model.HelloWorldBean;

import jakarta.servlet.http.HttpServletRequest;

@RestController
//@Component
public class HelloWorldController {

	//@Autowired
	private MessageSource messageSource;

	@Autowired
	public HelloWorldController(MessageSource messageSource) {
		this.messageSource = messageSource;
	}

	@RequestMapping(path = "/hello-world", method = RequestMethod.GET)
	public String helloWorld(HttpServletRequest req) {
		System.out.println("URI:" + req.getRequestURI());
		return "Hello-World";
	}

	@GetMapping(path = "/hello-world-bean")
	public HelloWorldBean helloWorldBean() {
		return new HelloWorldBean("Hello-world-Bean");
	}

	@GetMapping(path = "/hello-world-path-variable/{name}")
	public HelloWorldBean helloWorldPathVaraible(@PathVariable String name) {
		return new HelloWorldBean(String.format("Hello world, %s", name));
	}

	@GetMapping(path = "/hello-internationalization")
	public String HelloWorldBeanInternationalization() {
		Locale locale = new Locale("nl");
		//locale.setDefault(new Locale("nl"));
		return messageSource.getMessage("good.morning", null, "default value", locale);

	}
	
	@GetMapping("/greet")
    public String greet(@RequestHeader(name = "ax", required = false) Locale locale) {
        return messageSource.getMessage("good.morning", null,"default value",locale);
    }
}
