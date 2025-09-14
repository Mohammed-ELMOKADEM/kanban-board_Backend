package com.mohaTech.KanbanBoard.service;

import com.mohaTech.KanbanBoard.model.Status;
import com.mohaTech.KanbanBoard.model.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaskService {

    List<Task> getAllTasks();
    Task getTask(Integer id);
    Task addTask(Task task);
    Task updateStatus(Integer id, String newStatus);
    void deleteTask(Integer id);

    Task addMember(Integer taskId, List<Integer> memberId);
    Task addLabel(Integer taskId, String label);
}
