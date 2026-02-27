package com.book.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.book.Entity.User;
import com.book.Repository.UserRepository;

@Controller
public class UserController {

	@Autowired
	UserRepository userRepository;	
	
	
	@GetMapping("/userlist")
	public String users(Model model) {
		List<User> userList = userRepository.findAll();
		
		model.addAttribute("data",userList);
		
		return "user";
	}
	
	
}
