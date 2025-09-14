package com.mohaTech.KanbanBoard.repository;

import com.mohaTech.KanbanBoard.model.Label;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabelRepository extends JpaRepository<Label, Integer> {

    Label getLabelByLabel(String label);
}
