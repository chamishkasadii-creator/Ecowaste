package com.example.collectionservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/collections")
public class CollectionController {

    private final CollectionService service;

    public CollectionController(CollectionService service) {
        this.service = service;
    }

    @GetMapping
    public List<CollectionTask> getAll() {
        return service.getAll();
    }

    @PostMapping
    public CollectionTask create(@RequestBody CollectionTask task) {
        return service.create(task);
    }

    @PutMapping("/{id}")
    public CollectionTask update(
            @PathVariable Long id,
            @RequestBody CollectionTask task) {
        return service.update(id, task);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}