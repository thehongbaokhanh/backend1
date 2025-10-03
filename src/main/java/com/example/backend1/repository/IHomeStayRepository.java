package com.example.backend1.repository;

import com.example.backend1.model.City;
import com.example.backend1.model.HomeStay;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IHomeStayRepository extends JpaRepository<HomeStay, Long> {
    // Nếu bạn chỉ muốn tìm theo tên city (không cần entity City)
    List<HomeStay> findByCity_Name(String name);
}
