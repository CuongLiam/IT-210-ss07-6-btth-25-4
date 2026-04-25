package com.example.doctor.repository;

import com.example.doctor.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {

    private static List<Doctor> doctors = new ArrayList<>();

    public DoctorRepository() {
        if (doctors.isEmpty()) {
            doctors.add(new Doctor(1,"Nguyen Van A","Tim mạch",10,"0901111111","HCM","doctor1.jpg"));
            doctors.add(new Doctor(2,"Tran Thi B","Da liễu",7,"0902222222","Hà Nội","doctor2.jpg"));
            doctors.add(new Doctor(3,"Le Van C","Nhi khoa",12,"0903333333","Đà Nẵng","doctor3.jpg"));
            doctors.add(new Doctor(4,"Pham Thi D","Răng hàm mặt",5,"0904444444","Cần Thơ","doctor4.jpg"));
            doctors.add(new Doctor(5,"Hoang Van E","Thần kinh",15,"0905555555","Bình Dương","doctor5.jpg"));
        }
    }

    public List<Doctor> findAll() {
        return doctors;
    }
}