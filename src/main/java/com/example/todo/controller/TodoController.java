package com.example.todo.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.service.TodoService;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public ResponseEntity<List<TodoModel>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTodo());
    }

    @GetMapping("getTodoById/{id}")
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));
    }

    @PostMapping
    public ResponseEntity<TodoModel> createTodo(@RequestBody TodoRequest request) {
        return new ResponseEntity<>(todoService.postTodo(request), HttpStatus.CREATED);
    }

    @PutMapping("updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable Long id, @RequestBody TodoRequest request) {
        return ResponseEntity.ok(todoService.updateTodo(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
