package com.kouba.manager.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.Task;
@Repository
public interface TaskRepo extends CrudRepository<Task, Long> {
	//I will use this to get the tasks from the project and display them
	List<Task> findAllBySelectedProject(Project project);

}
