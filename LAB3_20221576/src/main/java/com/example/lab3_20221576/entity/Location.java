package com.example.lab3_20221576.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "locations")
@Getter
@Setter
public class Location {
    @Id
    private Integer location_id;
    private String city;
    // Otros campos como street_address o state_province si los necesitas
}