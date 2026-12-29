package com.worksphere.worksphere.controller;
import com.worksphere.worksphere.model.Comment;
import com.worksphere.worksphere.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins="*")
public class CommentController {
    @Autowired
    private CommentRepository commentRepository;
    @GetMapping
    public List<Comment> getAll(){ return commentRepository.findAll(); }
    @PostMapping
    public Comment create(@RequestBody Comment c){ return commentRepository.save(c); }
    @GetMapping("/task/{taskId}")
    public List<Comment> byTask(@PathVariable Long taskId){ return commentRepository.findByTaskId(taskId); }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){ commentRepository.deleteById(id); return "Comment deleted successfully"; }
}
