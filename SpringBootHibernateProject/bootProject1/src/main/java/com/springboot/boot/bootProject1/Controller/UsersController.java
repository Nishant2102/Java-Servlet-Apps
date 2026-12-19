package com.springboot.boot.bootProject1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.springboot.boot.bootProject1.Dto.UsersDto;
import com.springboot.boot.bootProject1.services.UsersService;

@Controller
public class UsersController {

	@Autowired
	UsersService usersService;
	
	@RequestMapping(method=RequestMethod.GET,value="/login")
	public void prepareUser(Model data) {
		data.addAttribute("objUsers", new UsersDto());
	}
	
	@RequestMapping("/authenticate")
	public ModelAndView authenticate(@ModelAttribute("objUsers")UsersDto dto) {
		if(usersService.authenticateUser(dto.getUsername(), dto.getPassword())){
			return new ModelAndView ("welcome", "data", dto);
		}
		else {
			return new ModelAndView("failure", "message", "Invalid login");
		}
	}
	
	
	
}
