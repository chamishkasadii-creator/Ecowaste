package com.example.wasterequestservice;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WasteRequestRepository
        extends JpaRepository<WasteRequest, Long> {
}
