package com.kouba.manager.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.User;
@Repository
public interface ProjectRepo extends CrudRepository<Project, Long> {
	List<Project> findAll();
	List<Project> findAllByMembers(User user);
	List<Project> findByMembersNotContains(User user);
	


}
