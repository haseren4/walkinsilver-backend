package com.example.trial.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@Table(name = "degree")
public class Degree {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "degree_level")
    private String level;

    @Column(name = "institution")
    private String institution;

    @Column(name = "start_date")
    private LocalDate startDate;     // prefer java.time over java.sql.Date

    @Column(name = "complete_date")
    private LocalDate completeDate;

    @OneToMany(mappedBy = "degree", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<WGUClass> wguClasses = new ArrayList<>();
}
