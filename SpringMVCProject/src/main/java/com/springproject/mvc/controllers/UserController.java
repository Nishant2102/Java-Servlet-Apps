package com.springproject.mvc.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springproject.beans.Users;
import com.springproject.dao.UsersDao;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UserController {
	@Autowired
	UsersDao usersDao;
	
	@Autowired
	HttpSession session;
	

	@RequestMapping("/login")
	public void prepareUser(Model data) {
		data.addAttribute("objUser",new Users());
	}
	
	@RequestMapping("/authenticate")
	public String authenticate(@ModelAttribute("objUser") Users objUser) {
		try {
			Users dbUser = usersDao	.getUser(objUser.getUserName());
			if (objUser.getPassword().equals(dbUser.getPassword())) {
				session.setAttribute("userName",  objUser.getUserName());
				return "forward:dashboard";
			}
		} catch (EmptyResultDataAccessException ignored) {
		}
		return "forward:login";
	}
	
	@RequestMapping("/newUser")
	public void newUser(Model data) {
		data.addAttribute("objUser", new Users());
	}
	
	@RequestMapping("/validateUser")
	public String ValidateUser(@Valid @ModelAttribute("objUser") Users objUser, BindingResult result) {
		if(result.hasErrors()) return "newUser";
		else return "forward:saveUser";
	}
	
	@RequestMapping("/saveUser")
	public String saveUser(@ModelAttribute("objUser") Users objUser) {
		usersDao.createNewUser(objUser);
		return "login";
	}
	
	}
