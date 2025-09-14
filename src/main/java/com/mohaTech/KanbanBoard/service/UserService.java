package com.mohaTech.KanbanBoard.service;

import com.mohaTech.KanbanBoard.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    List<User> getAllUsers();
}
