package com.example.collectionservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Arrays;

@org.springframework.stereotype.Service

public class CollectionService {

    private final CollectionRepository repository;

    private final RestClient client = RestClient.builder()
            .baseUrl("http://localhost:8082")
            .build();

    public CollectionService(CollectionRepository repository) {
        this.repository = repository;
    }

    public record WasteInfo(Long id, String customerName,
                            String address, String collectionDate) {}

    private void validateRequest(CollectionTask task) {

        if (task.getRequestId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Request ID required");
        }

        WasteInfo[] requests;

        try {
            requests = client.get()
                    .uri("/requests")
                    .retrieve()
                    .body(WasteInfo[].class);
        } catch (RestClientException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Waste Request Service unavailable");
        }

        if (requests == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Invalid service response");
        }

        WasteInfo request = Arrays.stream(requests)
                .filter(r -> task.getRequestId().equals(r.id()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Waste request not found"));

        task.setCustomerName(request.customerName());
        task.setAddress(request.address());

        if (task.getCollectionDate() == null ||
                task.getCollectionDate().isBlank()) {
            task.setCollectionDate(request.collectionDate());
        }
    }

    private void syncStatus(CollectionTask task) {

        if ("Completed".equalsIgnoreCase(task.getStatus())) {

            try {
                client.put()
                        .uri("/requests/{id}/complete",
                                task.getRequestId())
                        .retrieve()
                        .toBodilessEntity();

            } catch (RestClientException e) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Unable to synchronize request status");
            }
        }
    }

    public List<CollectionTask> getAll() {
        return repository.findAll();
    }

    public CollectionTask create(CollectionTask task) {

        validateRequest(task);
        task.setId(null);
        task.setStatus("Scheduled");

        return repository.save(task);
    }

    public CollectionTask update(Long id,
                                 CollectionTask task) {

        repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));

        validateRequest(task);
        task.setId(id);

        syncStatus(task);

        return repository.save(task);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}