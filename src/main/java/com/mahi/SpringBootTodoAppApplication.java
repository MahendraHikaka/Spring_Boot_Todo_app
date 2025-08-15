package com.mahi;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mahi.domain.Todo;
import com.mahi.repository.TodoRepository;

@SpringBootApplication
public class SpringBootTodoAppApplication implements CommandLineRunner {

    @Autowired
    private TodoRepository todoRepository;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootTodoAppApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // Create and save a single Todo
        Todo test = new Todo("Python ML", "Its completed");
        todoRepository.save(test);

        System.out.println(test);

        // Create and save multiple Todos
        List<Todo> todos = Arrays.asList(
                new Todo("Learn Spring", "Yes"),
                new Todo("Learn Driving", "No"),
                new Todo("Go for a Walk", "No"),
                new Todo("Cook Dinner", "Yes")
        );

        todoRepository.saveAll(todos);
    }
}
