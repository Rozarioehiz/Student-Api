package com.studentApi.data.repositories;

import com.studentApi.data.models.Students;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Students, String> {
}
