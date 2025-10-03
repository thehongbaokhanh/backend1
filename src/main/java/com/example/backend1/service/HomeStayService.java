package com.example.backend1.service;

import com.example.backend1.model.HomeStay;
import com.example.backend1.repository.ICityRepository;
import com.example.backend1.repository.IHomeStayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeStayService implements IHomeStayService {

    @Autowired
    private IHomeStayRepository homeStayRepository;

    @Autowired
    private ICityRepository cityRepository;

    @Override
    public List<HomeStay> findAll() {
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        return homeStayRepository.findAll(sort);
    }

    @Override
    public HomeStay findById(Long id) {
        return homeStayRepository.findById(id).orElse(null);
    }

    @Override
    public void save(HomeStay t) {
        homeStayRepository.save(t);
    }

    @Override
    public void delete(Long id) {
        homeStayRepository.deleteById(id);
    }

    @Override
    public List<HomeStay> findByCity_Name(String name) {
        return homeStayRepository.findByCity_Name(name);
    }
}
