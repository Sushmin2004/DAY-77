package com.hib;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @Column(name = " Stud_id")
    private int Stud_Id;
    private  String Stud_Name;
    private String Stud_tech;

    public int getStud_Id() {
        return Stud_Id;
    }

    public void setStud_Id(int stud_Id) {
        Stud_Id = stud_Id;
    }

    public String getStud_Name() {
        return Stud_Name;
    }

    public void setStud_Name(String stud_Name) {
        Stud_Name = stud_Name;
    }

    public String getStud_tech() {
        return Stud_tech;
    }

    public void setStud_tech(String stud_tech) {
        Stud_tech = stud_tech;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Stud_Id=" + Stud_Id +
                ", Stud_Name='" + Stud_Name + '\'' +
                ", Stud_tech='" + Stud_tech + '\'' +
                '}';
    }
}
