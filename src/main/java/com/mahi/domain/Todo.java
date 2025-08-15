package com.mahi.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String todoItem;
    private String completed;

    // Default constructor for JPA
    public Todo() {}

    // Constructor without ID (let JPA generate it)
    public Todo(String todoItem, String completed) {
        this.todoItem = todoItem;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public String getTodoItem() {
        return todoItem;
    }

    public void setTodoItem(String todoItem) {
        this.todoItem = todoItem;
    }

    public String getCompleted() {
        return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Todo [id=" + id + ", todoItem=" + todoItem + ", completed=" + completed + "]";
    }
}
