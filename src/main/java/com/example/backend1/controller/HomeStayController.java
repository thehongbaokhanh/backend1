package com.example.backend1.controller;

import com.example.backend1.model.City;
import com.example.backend1.model.HomeStay;
import com.example.backend1.service.CityService;
import com.example.backend1.service.HomeStayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/homestays")
public class HomeStayController {
    @Autowired
    private  HomeStayService homeStayService;

    @Autowired
    private  CityService cityService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("homestays", homeStayService.findAll());
        model.addAttribute("cities", cityService.findAll()); // để dùng trong tìm kiếm
        return "list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("homestay", homeStayService.findById(id));
        return "homestay/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("homestay", new HomeStay());
        model.addAttribute("cities", cityService.findAll());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("homestay") HomeStay homestay) {
        homeStayService.save(homestay);
        return "redirect:/homestays";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("homestay", homeStayService.findById(id));
        model.addAttribute("cities", cityService.findAll());
        return "form";
    }

    @GetMapping("/search")
    public String search(@RequestParam("cityId") Long cityId, Model model) {
        City city = cityService.findById(cityId);
        List<HomeStay> homestays = homeStayService.findByCity_Name(city.getName());
        model.addAttribute("homestays", homestays);
        model.addAttribute("cities", cityService.findAll());
        return "list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        homeStayService.delete(id);
        return "redirect:/homestays";
    }
}

