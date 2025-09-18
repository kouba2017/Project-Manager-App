package com.kouba.manager.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.kouba.manager.models.Project;
import com.kouba.manager.models.User;
@Repository
public interface UserRepo extends CrudRepository<User, Long> {
	Optional<User> findByEmail(String email);
	
	List<User> findAllByProjectList(Project project);
	boolean existsById(Long id);

}
