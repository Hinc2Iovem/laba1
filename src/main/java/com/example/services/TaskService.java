package com.example.services;

import com.example.dtos.TaskDTO;
import com.example.mappers.TaskMapper;
import com.example.models.Task;
import com.example.repositories.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@Transactional
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo) { this.repo = repo; }


    public List<TaskDTO> list() {
        return repo.findAll().stream().map(TaskMapper::toDTO).toList();
    }
    public TaskDTO get(Long id) {
        return repo.findById(id).map(TaskMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Task not found: " + id));
    }
    public TaskDTO create(TaskDTO dto) {
        Task saved = repo.save(TaskMapper.fromDTO(dto));
        return TaskMapper.toDTO(saved);
    }
    public TaskDTO update(Long id, TaskDTO dto) {
        Task t = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
        TaskMapper.update(t, dto);
        return TaskMapper.toDTO(t);
    }
    public void delete(Long id) { repo.deleteById(id); }
}