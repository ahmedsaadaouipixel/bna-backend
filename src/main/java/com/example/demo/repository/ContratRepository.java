package com.example.demo.repository;

import com.example.demo.model.Contrat;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ContratRepository extends MongoRepository<Contrat, String> {
    List<Contrat> findByUserId(String userId);
}