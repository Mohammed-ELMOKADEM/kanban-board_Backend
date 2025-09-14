package com.mohaTech.KanbanBoard.controller;

import com.mohaTech.KanbanBoard.model.Task;
import com.mohaTech.KanbanBoard.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task/")
@CrossOrigin(origins = "http://localhost:4200/")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("allTasks")
    private List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("{id}")
    private Task getTask(@PathVariable Integer id){
        return taskService.getTask(id);
    }

    @PostMapping("createTask")
    private Task addNewTask(@RequestBody Task task){
       return taskService.addTask(task);
    }

    @PutMapping("updateStatus/tasks/{id}/status/{newStatus}")
    private Task updateStatus(@PathVariable(name = "id") Integer id, @PathVariable(name = "newStatus") String newStatus){
        return taskService.updateStatus(id,newStatus);
    }

    @DeleteMapping("deleteTask/{id}")
    private void deleteTask(@PathVariable(name = "id") Integer id){
        taskService.deleteTask(id);
    }

    @PostMapping("addMember/{taskId}/{memberId}")
    private Task addMember(@PathVariable(name="taskId") Integer taskId, @PathVariable(name = "memberId") List<Integer> memberId){
        return taskService.addMember(taskId,memberId);
    }
    @PostMapping("addLabel/{taskId}/{label}")
    private Task addLabel(@PathVariable(name="taskId") Integer taskId, @PathVariable(name = "label") String label){
        return taskService.addLabel(taskId,label);
    }
}
