package com.mahi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mahi.domain.Todo;
import com.mahi.repository.TodoRepository;

import java.util.Optional;

@Controller
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping("/")
    public String index() {
        return "index"; // remove .html if using templates
    }

    @GetMapping("/todos")
    public String todos(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        return "todos";
    }

    @PostMapping("/todoNew")
    public String add(@RequestParam String todoItem, @RequestParam String status) {
        Todo todo = new Todo();
        todo.setTodoItem(todoItem);
        todo.setCompleted(status);
        todoRepository.save(todo);
        return "redirect:/todos";
    }


    @PostMapping("/todoDelete/{id}")
    public String delete(@PathVariable long id) {
        todoRepository.deleteById(id);
        return "redirect:/todos"; 
    }

    @PostMapping("/todoUpdate/{id}")
    public String update(@PathVariable long id) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);
        if (optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            todo.setCompleted("Yes".equals(todo.getCompleted()) ? "No" : "Yes");
            todoRepository.save(todo);
        }
        return "redirect:/todos";
    }
}
