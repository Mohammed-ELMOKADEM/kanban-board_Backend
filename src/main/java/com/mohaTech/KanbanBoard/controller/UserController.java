package com.mohaTech.KanbanBoard.controller;


import com.mohaTech.KanbanBoard.model.User;
import com.mohaTech.KanbanBoard.service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user/")
@CrossOrigin(origins = "http://localhost:4200/")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("getAll")
    private List<User> getAll(){
        return userService.getAllUsers();
    }
}
