package com.example.wasterequestservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/requests")
public class WasteRequestController {

    private final WasteRequestService service;

    public WasteRequestController(WasteRequestService service) {
        this.service = service;
    }

    @GetMapping
    public List<WasteRequest> getAll() {
        return service.getAll();
    }

    @PostMapping
    public WasteRequest create(@RequestBody WasteRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public WasteRequest update(
            @PathVariable Long id,
            @RequestBody WasteRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PutMapping("/{id}/complete")
    public WasteRequest complete(@PathVariable Long id) {
        return service.complete(id);
    }
}