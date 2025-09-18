package com.kouba.manager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.kouba.manager.models.LoginUser;
import com.kouba.manager.models.User;
import com.kouba.manager.services.ProjectService;
import com.kouba.manager.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UserController {
	@Autowired
	private UserServices userService;
	@Autowired
	private ProjectService projectService;
	
	
	//authentication page
	
	
	@GetMapping("/")
	public String renderLogReg(Model model) {
		model.addAttribute("newUser",new User());
		model.addAttribute("newLogin", new LoginUser());
		return "logreg.jsp";
	}
	
	
	//REGISTER
	
	
	@PostMapping("/register")
	public String processRegister(
			@Valid @ModelAttribute("newUser") User newUser,
			BindingResult result,
			Model model, HttpSession session) {
		User registeredUser=userService.register(newUser,result); 
		if(result.hasErrors()) {
			//model.addAttribute("newUser",new User());
			model.addAttribute("newLogin", new LoginUser());
			return "logreg.jsp";
		}else {
			session.setAttribute("userId", registeredUser.getId());
			session.setAttribute("userName", registeredUser.getUserName());
			session.setAttribute("current_user", registeredUser);
			return "redirect:/dashboard";
		}
	}
	
	
	//login
	
	
	@PostMapping("/login")
	public String processLogin(
			@Valid @ModelAttribute("newLogin") LoginUser newLogin,
			BindingResult result,
			Model model,
			HttpSession session) {
		
		User loggedUser=userService.login(newLogin,result); 
		if(result.hasErrors()) {
			model.addAttribute("newUser",new User());
			//model.addAttribute("newLogin", new LoginUser());
			return "logreg.jsp";
		}else {
			session.setAttribute("userId", loggedUser.getId());
			session.setAttribute("userName", loggedUser.getUserName());
			session.setAttribute("current_user", loggedUser);
			return "redirect:/dashboard";
		}
	}
	
	
	///dashboard
	
	
	@GetMapping("/dashboard")
	public String dashboard(HttpSession session,Model model) {
		//if no user is registered or logged in ---
		//route protection
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}
		
		model.addAttribute("userName", session.getAttribute("userName"));
		Long loggedId=(Long)session.getAttribute("userId");
		model.addAttribute("loggedId", loggedId);
		//Joined projects
		model.addAttribute("projectList",projectService.getAssignedProj(userService.findUser(loggedId)));
		//owned projects
		model.addAttribute("ownedProjects",projectService.getOwnedProjects(userService.findUser(loggedId)));
		//not joined
		model.addAttribute("unjoinedProj", projectService.getNotAssignedProj(userService.findUser(loggedId)));
		return "dashboard.jsp";
	}
	
	///LOGOUT
	
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
		
	}
}
