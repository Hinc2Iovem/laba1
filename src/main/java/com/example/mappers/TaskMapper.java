package com.example.mappers;

public class TaskMapper {
    public static TaskDTO toDTO(Task t) {
        return new TaskDTO(t.getId(), t.getTitle(), t.getDescription(), t.getStatus());
    }
    public static Task fromDTO(TaskDTO dto) {
        Task t = new Task();
        t.setId(dto.id());
        t.setTitle(dto.title());
        t.setDescription(dto.description());
        if (dto.status() != null) t.setStatus(dto.status());
        return t;
    }
    public static void update(Task t, TaskDTO dto) {
        if (dto.title() != null) t.setTitle(dto.title());
        if (dto.description() != null) t.setDescription(dto.description());
        if (dto.status() != null) t.setStatus(dto.status());
    }
}