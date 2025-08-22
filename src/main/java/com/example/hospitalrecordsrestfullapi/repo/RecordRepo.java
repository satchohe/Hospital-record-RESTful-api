package com.example.hospitalrecordsrestfullapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepo extends JpaRepository<Record, Long> {
}
