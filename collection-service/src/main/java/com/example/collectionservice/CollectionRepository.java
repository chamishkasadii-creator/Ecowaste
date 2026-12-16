package com.example.collectionservice;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CollectionRepository
        extends JpaRepository<CollectionTask, Long> {
}
