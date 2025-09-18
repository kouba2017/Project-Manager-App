package com.kouba.manager.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.Task;
import com.kouba.manager.models.User;
import com.kouba.manager.services.ProjectService;
import com.kouba.manager.services.TaskService;
import com.kouba.manager.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller

public class ProjectController {
	
	@Autowired
	private ProjectService projectService;
	
	@Autowired
	private  UserServices userService;
	
	@Autowired 
	private TaskService taskService;
	
	public ProjectController(ProjectService projectService, UserServices userservice,TaskService taskService) {
		//bookservice has all the crud functionalities
		this.projectService=projectService;
		this.userService=userservice;
		this.taskService=taskService;
	}
	
	@GetMapping("/projects/new")
	public String new_project(@ModelAttribute("newProject") Project newProject,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}
		
		return "newProject.jsp";
	}
	@PostMapping("/projects/new")
	public String create(@Valid @ModelAttribute("newProject") Project newProject, BindingResult result ,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		if(result.hasErrors()) {
			return "newProject.jsp";
		}
		else {
			projectService.createProject(newProject);
			return "redirect:/dashboard";
		}
	}
	
	//JOIN TEAM
	@GetMapping("/join/{id}")
	public String joinTeam(@PathVariable("id")Long id, HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProject=projectService.findProject(id);
		User thisUser=userService.findUser((Long)session.getAttribute("userId"));
		projectService.joinTeam(selectedProject, thisUser);
		return "redirect:/dashboard";
	}
	
	//LEAVE TEAM
	@GetMapping("/leave/{id}")
	public String leaveTeam(@PathVariable("id")Long id, HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProject=projectService.findProject(id);
		User thisUser=userService.findUser((Long)session.getAttribute("userId"));
		projectService.leaveTeam(selectedProject, thisUser);
		return "redirect:/dashboard";
	}
	
	//EDIT PROJ
	@GetMapping("/edit/{project_id}")
	public String editPage(Model model,@PathVariable("project_id") Long id,@ModelAttribute("newProject") Project newProject,HttpSession session ) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProj=projectService.findProject(id);
		List<User> joinedUsers=selectedProj.getMembers();
		session.setAttribute("joinedUsers", joinedUsers);
		model.addAttribute("project",selectedProj);
		return "editProject.jsp";
	}
	
	@PutMapping("/edit/{project_id}")
	public String update(@Valid@ModelAttribute("newProject") Project newProject, BindingResult result,Model model,@PathVariable("project_id") Long id,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProj=projectService.findProject(id);
		if(result.hasErrors()) {
			model.addAttribute("project",selectedProj);
			return "editProject.jsp";
		}else {
			List<User> users= (List<User>) session.getAttribute("joinedUsers");
			newProject.setMembers(users);
			projectService.updateProject(newProject);
			return "redirect:/dashboard";
		}
	}
	
	//Display One Proj
	@GetMapping("/project/{id}")
	public String displayOne(@PathVariable("id") Long id,Model model,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Long loggedId=(Long)session.getAttribute("userId");
		model.addAttribute("loggedId", loggedId);
		Project selectedProject=projectService.findProject(id);
		model.addAttribute("project", selectedProject);
		//Add An authorized 
		boolean authorized=userService.userExist(userService.findUser(loggedId), selectedProject);
		model.addAttribute("authorized", authorized);
		return "displayProj.jsp";
		
	}
	
	//DELETE
	@DeleteMapping("/projects/{id}")
	public String deleteone(@PathVariable("id") Long id,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		
		projectService.deleteProject(id);
		return "redirect:/dashboard";
	}
	
	//**********************
	//THOSE ARE FOR THE TASK
	//***************
	
	@GetMapping("/tasks/{project_id}")
	public String allAbtTask(@PathVariable("project_id") Long projectId,Model model,@ModelAttribute("newTask") Task newTask,HttpSession session ) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProj=projectService.findProject(projectId);
		model.addAttribute("taskList", taskService.getAllByProject(selectedProj));
		model.addAttribute("userId",session.getAttribute("userId"));
		model.addAttribute("project",selectedProj);
		return "tasks.jsp";
	}
	
	@PostMapping("/tasks/{project_id}")
	public String addTask(@PathVariable("project_id") Long projectId,Model model,@Valid @ModelAttribute("newTask") Task newTask,BindingResult result,HttpSession session) {
		if(session.getAttribute("userId")==null) {
			return "redirect:/";
		}

		Project selectedProj=projectService.findProject(projectId);
		if(result.hasErrors()) {
			model.addAttribute("taskList", taskService.getAllByProject(selectedProj));
			model.addAttribute("project",selectedProj);
			model.addAttribute("userName",session.getAttribute("userName"));
			return "tasks.jsp";
		}
		taskService.create(newTask);
		return "redirect:/tasks/{project_id}";
	}
	
	
}
