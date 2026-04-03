package com.example.demo.repository;

import com.example.demo.model.Sinistre;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SinistreRepository extends MongoRepository<Sinistre, String> {

    // récupérer sinistres d’un user
    List<Sinistre> findByUserId(String userId);
}