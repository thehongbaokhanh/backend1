package com.example.backend1.service;

import com.example.backend1.model.City;

import java.util.List;

public interface ICityService {
    List<City> findAll();
    City findById(Long id);
    void save(City t);
    void delete(Long id);
}
