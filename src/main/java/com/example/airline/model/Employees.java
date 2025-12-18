package com.example.airline.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@PrimaryKeyJoinColumn(name = "id_user") // uses the same primary key as Users
public class Employees extends Users {

    private Integer numEmp;
    private String profession;
    private String title;

    // REQUIRED by JPA
    public Employees() {}

    public Employees(String firstName, String lastName, String address, String email, String phone, LocalDate birthDate,
                     Integer numEmp, String profession, String title) {
        super(firstName, lastName, address, email, phone, birthDate);
        this.numEmp = numEmp;
        this.profession = profession;
        this.title = title;
    }

    // Getters
    public Integer getNumEmp() {
        return numEmp;
    }

    public String getProfession() {
        return profession;
    }

    public String getTitle() {
        return title;
    }

    // Setters
    public void setNumEmp(Integer numEmp) {
        this.numEmp = numEmp;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
