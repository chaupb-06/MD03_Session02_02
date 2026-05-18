package com.example.__Layer_Architecture.service.impl;

import com.example.__Layer_Architecture.model.entity.Task;
import com.example.__Layer_Architecture.repository.ITaskRepository;
import com.example.__Layer_Architecture.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService implements ITaskService {
    private final ITaskRepository taskRepository;
    @Autowired
    public TaskService(ITaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }
}
