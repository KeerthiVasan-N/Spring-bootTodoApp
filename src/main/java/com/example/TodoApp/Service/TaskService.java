package com.example.TodoApp.Service;

import com.example.TodoApp.Entities.Task;
import com.example.TodoApp.Repository.TaskRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    public final TaskRepository taskRepository;


    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public List<Task> getAllTask(){
        return taskRepository.findAll();

    }


    public void createTask(String description) {
        Task itm=new Task();
        itm.setTaskDescription(description);
        itm.setStatus(0);
        taskRepository.save(itm);
    }
    public void deleteTask(Long id) {
          taskRepository.deleteById(id);
    }
    public void setStatus(Long prev) {
      Task t=  taskRepository.findById(prev).orElseThrow(()->new IllegalArgumentException("Invalide Id"));
      t.setStatus(t.getStatus()==0?1:0);
      taskRepository.save(t);
    }
}
