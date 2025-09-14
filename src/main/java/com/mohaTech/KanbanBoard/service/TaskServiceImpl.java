package com.mohaTech.KanbanBoard.service;

import com.mohaTech.KanbanBoard.model.Label;
import com.mohaTech.KanbanBoard.model.Status;
import com.mohaTech.KanbanBoard.model.Task;
import com.mohaTech.KanbanBoard.model.User;
import com.mohaTech.KanbanBoard.repository.LabelRepository;
import com.mohaTech.KanbanBoard.repository.TaskReporsitory;
import com.mohaTech.KanbanBoard.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskReporsitory taskRepository;
    private final UserRepository userRepository;

    private final LabelRepository labelRepository;

    public TaskServiceImpl(TaskReporsitory taskReporsitory, UserRepository userRepository, LabelRepository labelRepository) {
        this.taskRepository = taskReporsitory;
        this.userRepository = userRepository;
        this.labelRepository = labelRepository;
    }

    @Override
    public List<Task> getAllTasks() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println((User) authentication.getPrincipal());
        return taskRepository.getTasksByMembersContaining((User) authentication.getPrincipal());
    }

    @Override
    public Task getTask(Integer id) {
        return taskRepository.findById(id).orElseThrow();
    }

    @Override
    public Task addTask(Task task) {
        System.out.println(task.getMembers());
        task.setDueDate(new Date());
        return taskRepository.save(task);
    }

    @Override
    public Task updateStatus(Integer id, String newStatus) {
        Task task = taskRepository.findById(id).orElseThrow();

        task.setStatus(Status.valueOf(newStatus));

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Integer id) {
        Task task = taskRepository.findById(id).orElseThrow();
        taskRepository.delete(task);
    }

    @Override
    public Task addMember(Integer taskId, List<Integer> memberId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        List<User> member = userRepository.findAllById(memberId);
        for(User user : member){
            task.getMembers().add(user);
        }
        taskRepository.save(task);
        return task;
    }

    @Override
    public Task addLabel(Integer taskId, String label) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        Label label1 = labelRepository.getLabelByLabel(label);

        if(label1 != null){
            task.getLabels().add(label1);
        }else{
            Label lab = new Label();
            lab.setLabel(label);
            labelRepository.save(lab);
            task.getLabels().add(lab);
        }

        taskRepository.save(task);
        return task;
    }
}
