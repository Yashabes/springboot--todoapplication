package com.example.TodoApplication.Repositery;
import com.example.TodoApplication.Entity.Todo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public class todoRepositery {
    @PersistenceContext
    private EntityManager entitymanager;
    public List<Todo> findAll(){
        TypedQuery<Todo> typedquery = entitymanager.createQuery("from Todo",Todo.class);
        return typedquery.getResultList();
    }
    public Optional<Todo> findTODObyId(Long id){
        Todo todo =   entitymanager.find(Todo.class,id);
        return Optional.ofNullable(todo);
    }
    @Transactional
    public void updateTodo(Todo todo){
        entitymanager.merge(todo);
    }
    @Transactional
    public void save(Todo todo){
        entitymanager.persist(todo);
    }
    @Transactional
    public void deleteTodoByID(Long id){
        Todo todo = entitymanager.find(Todo.class,id);
        if(todo!=null){
            entitymanager.remove(todo);
        }
    }
}
