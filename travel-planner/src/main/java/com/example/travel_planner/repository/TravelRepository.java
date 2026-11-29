package com.example.travel_planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.travel_planner.entity.Travel;

@Repository
public interface TravelRepository extends JpaRepository<Travel, Integer> {

}