package com.mohaTech.KanbanBoard.repository;

import com.mohaTech.KanbanBoard.model.Task;
import com.mohaTech.KanbanBoard.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface TaskReporsitory extends JpaRepository<Task, Integer> {

    List<Task> getTasksByMembersContaining(User member);
}
