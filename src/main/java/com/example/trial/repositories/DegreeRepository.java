package com.example.trial.repositories;

import com.example.trial.domain.Degree;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface DegreeRepository extends CrudRepository<Degree, Integer> {
    @Query("SELECT d from Degree d")
    List<Degree> getAll();
    @Query("SELECT d from Degree d WHERE d.completeDate IS NULL")
    Degree getCurrentDegree();
}
