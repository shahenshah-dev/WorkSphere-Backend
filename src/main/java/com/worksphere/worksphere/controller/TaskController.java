package com.worksphere.worksphere.controller;
import com.worksphere.worksphere.model.Task;
import com.worksphere.worksphere.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins="*")
public class TaskController {
    @Autowired
    private TaskRepository taskRepository;
    @GetMapping
    public List<Task> getAll(){ return taskRepository.findAll(); }
    @PostMapping
    public Task create(@RequestBody Task t){ return taskRepository.save(t); }
    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id){ return taskRepository.findById(id).orElse(null); }
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id,@RequestBody Task t){ t.setId(id); return taskRepository.save(t); }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){ taskRepository.deleteById(id); return "Task deleted successfully"; }
    @PutMapping("/{id}/assign/{employeeId}")
    public Task assign(@PathVariable Long id,@PathVariable Long employeeId){
        Task t = taskRepository.findById(id).orElse(null);
        if(t != null){ t.setAssignedTo(employeeId); return taskRepository.save(t); }
        return null;
    }
    @GetMapping("/employee/{employeeId}")
    public List<Task> byEmployee(@PathVariable Long employeeId){ return taskRepository.findByAssignedTo(employeeId); }
    @GetMapping("/project/{projectId}")
    public List<Task> byProject(@PathVariable Long projectId){ return taskRepository.findByProjectId(projectId); }
}
