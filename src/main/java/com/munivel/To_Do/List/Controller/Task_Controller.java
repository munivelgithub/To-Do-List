package com.munivel.To_Do.List.Controller;

import com.munivel.To_Do.List.Model.Task;
import com.munivel.To_Do.List.Services.Task_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class Task_Controller {

    private final Task_Service service;

    public Task_Controller(Task_Service service) {
        this.service = service;// we mark it as service, constructor injecting dependency is injected durign the run time
    }

    @GetMapping
    public String getTasks(Model model){
        List<Task> task=service.getAllTasks();
        model.addAttribute("list_of_tasks",task);
        return "task";
    }

    @PostMapping
    public String createTask(@RequestParam String title){
        service.addTask(title);
        // after adding task is created i need to make sure that
        // task list is refreshe how to do this
        return  "redirect:/";//root url, it will redirect to the root url application
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable long id){
        service.delete(id);
        return "redirect:/";
    }
    @GetMapping("{id}/toggle")//type boolena
    public String toggle(@PathVariable long id){
        service.toggle(id);
        return "redirect:/";
    }
}




















//Spring creates the service object
//
//Spring sees @Service and creates:
//
//Task_Service service = new Task_Service();
//
//2. Spring creates the controller
//
//Spring sees your constructor:
//
//public Task_Controller(Task_Service service)
//
//
//It understands:
//
//➡️ "This controller needs a Task_Service object."
//
//3. Spring gives the service to the controller
//
//Spring calls your constructor like this:
//
//new Task_Controller(service);
//
//
//So the controller gets the service automatically.