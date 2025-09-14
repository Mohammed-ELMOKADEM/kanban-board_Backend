package com.mohaTech.KanbanBoard.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int taskId;

    private Status status;

    private String title;

    private String description;
    private Date dueDate;

    @ManyToMany
    private List<Label> labels;

    @ManyToMany
    private List<User> members;

    @Override
    public String toString(){
        return "Task{" +
                "taskId=" + taskId +
                ", status=" + status +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                '}';
    }
}
