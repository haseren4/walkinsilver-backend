package com.example.trial.Service;

import com.example.trial.domain.Degree;
import com.example.trial.repositories.DegreeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DegreeServiceImpl implements DegreeService {
    public DegreeRepository degreeRepository;
    @Autowired
    public void setDegreeRepository(DegreeRepository degreeRepository) {this.degreeRepository = degreeRepository ;}
    @Override
    public List<Degree> getAllDegrees() {
        return degreeRepository.getAll();
    }

    @Override
    public Degree getCurrentDegree() {
        return degreeRepository.getCurrentDegree();
    }
}
