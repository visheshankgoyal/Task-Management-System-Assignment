package com.assignment.service;

import java.util.List;

import com.assignment.entity.User;

public interface UserService {
	void deleteUser(Long id);
    List<User> getAllUsers();
    User getUserById(Long id);
}
