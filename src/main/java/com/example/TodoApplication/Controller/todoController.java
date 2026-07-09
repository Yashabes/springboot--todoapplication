package com.example.TodoApplication.Controller;
import org.springframework.ui.Model;
import com.example.TodoApplication.Entity.Todo;
import com.example.TodoApplication.Service.todoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
public class todoController {
    @Autowired
    todoService todoservice;
    @RequestMapping(value = "/addtodo" , method = RequestMethod.POST)
    @ResponseBody
    public String createTodo(@ModelAttribute Todo todo){
        todoservice.saveTodo(todo);
        return "success";
    }
    @RequestMapping("/")
    public String getAllTodo(Model model) {
        List<Todo> listOfTodos = todoservice.getAllTodos();
        model.addAttribute("todolist",listOfTodos);
        return "task";
    }
    @RequestMapping(value = "/updatetodo/{id}")
    public String updateTodo(@PathVariable Long id, @ModelAttribute Todo todo){
        todoservice.updateTodo(id,todo);
        return "redirect:/";
    }
    @RequestMapping(value="/deletetodo/{id}")
    public String deleteTodo(@PathVariable("id") Long id) {
        todoservice.deleteTodo(id);
        return "redirect:/";
    }
//    @RequestMapping
//    public String loadForm(){
//        return "task";
//    }

}
