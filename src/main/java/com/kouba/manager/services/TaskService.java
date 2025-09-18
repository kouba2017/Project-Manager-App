package com.kouba.manager.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.Task;
import com.kouba.manager.repositories.TaskRepo;
import com.kouba.manager.repositories.UserRepo;

@Service
public class TaskService {
	@Autowired 
	private TaskRepo taskRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	public TaskService(TaskRepo taskRepo) {
	     this.taskRepo = taskRepo;
	 }
	
	//I will need the create=> save
	//                getByProject=> findAllBy...
	public Task create(Task task) {
		return taskRepo.save(task);
	}
	
	public List<Task> getAllByProject(Project project){
		return taskRepo.findAllBySelectedProject(project);
	}
}
