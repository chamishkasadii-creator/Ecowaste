package com.example.wasterequestservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Value;
import java.util.List;

@org.springframework.stereotype.Service

public class WasteRequestService {

    private final WasteRequestRepository repository;
    private final RestClient customerClient;

    public WasteRequestService(
            WasteRequestRepository repository,
            @Value("${customer.service.username}") String username,
            @Value("${customer.service.password}") String password) {

        this.repository = repository;

        this.customerClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .defaultHeaders(headers ->
                        headers.setBasicAuth(username, password))
                .build();
    }

    public record CustomerInfo(Long id, String name) {}

    private void validateCustomer(WasteRequest request) {

        if (request.getCustomerId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer ID is required");
        }

        try {
            CustomerInfo customer = customerClient.get()
                    .uri("/customers/{id}", request.getCustomerId())
                    .retrieve()
                    .body(CustomerInfo.class);

            if (customer == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Empty customer response");
            }

            request.setCustomerName(customer.name());

        } catch (RestClientResponseException e) {

            if (e.getStatusCode().value() == 404) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Customer not found");
            }

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Customer Service error");

        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer Service unavailable");
        }
    }

    public List<WasteRequest> getAll() {
        return repository.findAll();
    }

    public WasteRequest create(WasteRequest request) {

        validateCustomer(request);

        request.setId(null);
        request.setStatus("Pending");

        return repository.save(request);
    }

    public WasteRequest update(
            Long id,
            WasteRequest request) {

        repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));

        validateCustomer(request);

        request.setId(id);

        return repository.save(request);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public WasteRequest complete(Long id) {

        WasteRequest request = repository.findById(id)
                .orElseThrow(() ->
                        new org.springframework.web.server.ResponseStatusException(
                                org.springframework.http.HttpStatus.NOT_FOUND));

        request.setStatus("Completed");

        return repository.save(request);
    }
}