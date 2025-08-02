package com.example.TodoApp.controller;

import com.example.TodoApp.Service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@AllArgsConstructor
public class TaskController {
    public final TaskService taskService;

   @GetMapping("/")
    public String getTask(Model model){
          var tasks=taskService.getAllTask();
                  model.addAttribute("tasks",tasks);
          return "taskks";

    }
    @PostMapping("/")
    public String CreateTask(@RequestParam String description){
        taskService.createTask(description);
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String  deleteId(@PathVariable Long id){
//       console.log("hjhhh");
        System.out.println("jjj");
       taskService.deleteTask(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    public String  desetStatus(@PathVariable Long id){
        taskService.setStatus(id);
        return "redirect:/";
    }

}



