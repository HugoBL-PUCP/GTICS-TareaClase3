package com.example.lab3_20221576.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "jobs")
@Getter
@Setter
public class Job {
    @Id
    private String job_id;
    private String job_title;
    private Integer min_salary;
    private Integer max_salary;
}