package com.example.travel_planner.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Travel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String destination;

    private String startDate;

    private String endDate;

    private double budget;

    private String travelType;
}