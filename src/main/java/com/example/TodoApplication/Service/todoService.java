package com.example.TodoApplication.Service;
import com.example.TodoApplication.Entity.Todo;
import com.example.TodoApplication.Repositery.todoRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class todoService {
    @Autowired
    todoRepositery todorepositery;
    public void saveTodo(Todo todo){
       todorepositery.save(todo);
    }
    public List<Todo> getAllTodos(){
        return todorepositery.findAll();
    }
    public void updateTodo(Long id,Todo newtodo){
        Optional<Todo> todoOldbox = todorepositery.findTODObyId(id);
        if(todoOldbox.isPresent()){
            Todo oldTodo = todoOldbox.get();
            oldTodo.setTaskContent(newtodo.getTaskContent());
            oldTodo.setCompletionStatus(newtodo.getCompletionStatus());
            todorepositery.updateTodo(oldTodo);
        }
    }
    public void deleteTodo(Long id){
        todorepositery.deleteTodoByID(id);
    }
}
