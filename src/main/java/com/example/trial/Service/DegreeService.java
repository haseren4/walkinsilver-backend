package com.example.trial.Service;

import com.example.trial.domain.Degree;

import java.util.List;

public interface DegreeService {
    public List<Degree> getAllDegrees();

    Degree getCurrentDegree();
}
