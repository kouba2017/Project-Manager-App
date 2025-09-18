package com.kouba.manager.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.User;
import com.kouba.manager.repositories.ProjectRepo;
import com.kouba.manager.repositories.UserRepo;



@Service
public class ProjectService {
	@Autowired 
	private ProjectRepo projectRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	public ProjectService(ProjectRepo projectRepository) {
	     this.projectRepo = projectRepository;
	 }
	 // returns all the books
	 public List<Project> allProjects() {
	     return projectRepo.findAll();
	 }
	 // creates a book
	 public Project createProject(Project project) {
	     return projectRepo.save(project);
	 }
	 // retrieves a book
	 public Project findProject(Long id) {
	     Optional<Project> optionalProject = projectRepo.findById(id);
	     if(optionalProject.isPresent()) {
	         return optionalProject.get();
	     } else {
	         return null;
	     }
	 }
	 public Project updateProject(Project project ) {
		 //I want to set the joined memebers
		 
		 return projectRepo.save(project);
	 }
	 public void deleteProject(Long id) {
		 Optional<Project> optionalProject = projectRepo.findById(id);
		 if(optionalProject.isPresent()) {
			 projectRepo.deleteById(id);
	  }
	 }
	 public List<Project> getOwnedProjects(User user){
		 	List<Project> projectLead=user.getOwnedProjects();
		 	
			return projectLead;
	}
	 public List<Project> getAssignedProj(User user){
		 return projectRepo.findAllByMembers(user);
	 }
	 public List<Project> getNotAssignedProj(User user){
		 return projectRepo.findByMembersNotContains(user);
	 }
	 
	public Project joinTeam(Project project, User member) {
		project.getMembers().add(member);
		return projectRepo.save(project);
	}
	
	public Project leaveTeam(Project project, User member) {
		project.getMembers().remove(member);
		return projectRepo.save(project);
	}

}
