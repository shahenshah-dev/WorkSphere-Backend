package com.worksphere.worksphere.controller;
import com.worksphere.worksphere.model.Project;
import com.worksphere.worksphere.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins="*")
public class ProjectController {
    @Autowired
    private ProjectRepository projectRepository;
    @GetMapping
    public List<Project> getAll(){ return projectRepository.findAll(); }
    @PostMapping
    public Project create(@RequestBody Project p){ return projectRepository.save(p); }
    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id){ return projectRepository.findById(id).orElse(null); }
    @PutMapping("/{id}")
    public Project update(@PathVariable Long id,@RequestBody Project p){ p.setId(id); return projectRepository.save(p); }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){ projectRepository.deleteById(id); return "Project deleted successfully"; }
}
