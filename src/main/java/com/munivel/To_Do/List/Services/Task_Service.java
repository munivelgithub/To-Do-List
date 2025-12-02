package com.munivel.To_Do.List.Services;

import com.munivel.To_Do.List.Model.Task;
import com.munivel.To_Do.List.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Task_Service {

    private final TaskRepository repository;

    public Task_Service(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks(){
        return  repository.findAll();

    }

    public void addTask(String title) {
       Task task=new Task();
       task.setTitle(title);
       task.setCompleted(false);
       repository.save(task);
    }

    public void delete(long id) {
        repository.deleteById(id);
    }

    public void toggle(long id) {
        // boolean file// if he compled means true else false
        Task task=repository.findById(id).orElse(null);
        task.setCompleted(!task.isCompleted());// reverse the false to true and true to false
        repository.save(task);

    }
}
