package com.assignment.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.entity.Task;

public interface TaskDao extends JpaRepository<Task, Long> { 
	List<Task> findByUsername(String username);
}
