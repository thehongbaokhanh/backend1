package com.example.backend1.service;

import com.example.backend1.model.HomeStay;

import java.util.List;

public interface IHomeStayService {
    List<HomeStay> findAll();
    HomeStay findById(Long id);
    void save(HomeStay t);
    void delete(Long id);
    List<HomeStay> findByCity_Name(String name);
}
