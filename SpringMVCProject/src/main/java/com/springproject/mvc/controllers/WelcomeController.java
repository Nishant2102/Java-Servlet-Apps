package com.springproject.mvc.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;




@Controller
public class WelcomeController {
	@RequestMapping("/welcome")
	public ModelAndView welcome() {
		return new ModelAndView("welcome", "data", "welcome to our first project");
	}
}
