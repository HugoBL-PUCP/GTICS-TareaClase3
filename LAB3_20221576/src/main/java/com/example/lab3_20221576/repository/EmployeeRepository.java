package com.example.lab3_20221576.repository;

import com.example.lab3_20221576.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Query("SELECT e FROM Employee e " +
            "WHERE e.first_name LIKE %?1% " +
            "OR e.last_name LIKE %?1% " +
            "OR e.job.job_title LIKE %?1% " +
            "OR e.department.department_name LIKE %?1% " +
            "OR e.department.location.city LIKE %?1%")
    List<Employee> findByOptimizedSearch(String search);
}