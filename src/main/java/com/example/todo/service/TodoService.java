package com.example.todo.service;

import java.util.List;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

public interface TodoService {
    TodoModel postTodo(TodoRequest request);
    List<TodoModel> getAllTodo();
    TodoModel getTodoById(Long id);
    TodoModel updateTodo(Long id, TodoRequest request);
    void deleteTodo(Long id);
}
