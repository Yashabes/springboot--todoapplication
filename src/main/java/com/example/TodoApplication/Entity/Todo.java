package com.example.TodoApplication.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="todotable")
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String taskContent;
    private boolean completionStatus;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public boolean getCompletionStatus() {
        return completionStatus;
    }
    public void setCompletionStatus(boolean completionStatus) {
        this.completionStatus = completionStatus;
    }
    public String getTaskContent() {
        return taskContent;
    }
    public void setTaskContent(String taskContent) {
        this.taskContent = taskContent;
    }
}
