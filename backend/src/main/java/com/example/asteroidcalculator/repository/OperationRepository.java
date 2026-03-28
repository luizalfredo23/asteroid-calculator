package com.example.asteroidcalculator.repository;

import com.example.asteroidcalculator.domain.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, String> {}
