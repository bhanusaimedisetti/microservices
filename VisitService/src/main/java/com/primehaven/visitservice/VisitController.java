package com.primehaven.visitservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/visits")
public class VisitController {

    private final VisitRepository repository;

    public VisitController(VisitRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Visit scheduleVisit(@RequestBody Visit visit) {
        return repository.save(visit);
    }

    @GetMapping
    public List<Visit> getAllVisits() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Visit getVisit(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteVisit(@PathVariable Long id) {
        repository.deleteById(id);
    }
}