package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@RestController
public class apiController {

    private final List<String> tasks = new ArrayList<>();

    private final ObjectMapper objectMapper;

    public apiController(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    //lista tarefas
    @GetMapping(path = "/task")
    public ResponseEntity<String> getTask() {
        return ResponseEntity.ok(objectMapper.writeValueAsString(tasks));
    }

  @PostMapping(path = "/task")
    public ResponseEntity<String> addTask(@RequestBody String task) {
        tasks.add(task);
        return ResponseEntity.ok("Tarefa adicionada com sucesso!");
    }

    @PutMapping(path = "/task/{index}")
    public ResponseEntity<String> editTask(@PathVariable int index, @RequestBody String newTask) {
        if (index < 0 || index >= tasks.size()) {
            return ResponseEntity.badRequest().body("Índice inválido.");
        }
        tasks.set(index, newTask);
        return ResponseEntity.ok("Tarefa editada com sucesso!");
    }

    @DeleteMapping(path = "/task/{index}")
    public ResponseEntity<String> DeleteTask(@PathVariable int index) {
        if (index < 0 || index >= tasks.size()) {
            return ResponseEntity.badRequest().body("Índice inválido.");
        }
        tasks.remove(index);
        return ResponseEntity.ok("Tarefa removida com sucesso!");
    }

    }