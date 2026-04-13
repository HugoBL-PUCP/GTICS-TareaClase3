package com.example.lab3_20221576.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "departments")
@Getter @Setter
public class Department {
    @Id
    private Integer department_id;
    private String department_name;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location; // Relación con Location para sacar la ciudad
}