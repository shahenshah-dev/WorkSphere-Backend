package com.worksphere.worksphere.controller;
import com.worksphere.worksphere.model.Report;
import com.worksphere.worksphere.repository.ReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins="*")
public class ReportController {
    @Autowired
    private ReportRepository reportRepository;
    @GetMapping
    public List<Report> getAll(){ return reportRepository.findAll(); }
    @PostMapping
    public Report create(@RequestBody Report r){ return reportRepository.save(r); }
    @GetMapping("/{id}")
    public Report getById(@PathVariable Long id){ return reportRepository.findById(id).orElse(null); }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){ reportRepository.deleteById(id); return "Report deleted successfully"; }
}
