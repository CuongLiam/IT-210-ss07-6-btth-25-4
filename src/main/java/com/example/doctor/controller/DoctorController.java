package com.example.doctor.controller;

import com.example.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DoctorController {

    @Autowired
    private DoctorService service;

    @GetMapping("/doctors")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", service.getAllDoctors());
        return "doctors/list";
    }
}