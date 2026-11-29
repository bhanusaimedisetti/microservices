
package com.primehaven.propertyservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    private final PropertyRepository repository;

    public PropertyController(PropertyRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Property addProperty(@RequestBody Property property) {
        return repository.save(property);
    }

    @GetMapping
    public List<Property> getAllProperties() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Property getProperty(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteProperty(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
