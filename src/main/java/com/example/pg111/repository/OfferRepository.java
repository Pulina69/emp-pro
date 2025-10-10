package com.example.pg111.repository;

import com.example.pg111.model.Offer;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfferRepository extends JpaRepository<Offer, Integer> {
}
