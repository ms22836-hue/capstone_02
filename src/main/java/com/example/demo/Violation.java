package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name = "Violation")
public class Violation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;

    private LocalTime time;

    private String type;

    @Column(name = "employee_id")
    private Integer employee_id;

    @Column(name = "manager_id")
    private Integer manager_id;

    public Violation() {
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() {
        return time;
    }
    public void setTime(LocalTime time) { this.time = time; }

    public String getType() {
        return type;
    }
    public void setType(String type) { this.type = type; }

    public Integer getEmployeeId() {
        return employee_id = employee_id;
    }
    public void setEmployeeId(Integer employee_id) { this.employee_id = employee_id; }

    public Integer getManagerId() {
        return manager_id;
    }
    public void setManagerId(Integer manager_id) { this.manager_id = manager_id; }

    private String memo;

    public String getMemo() {
        return memo;
    }
    public void setMemo(String memo) {
        this.memo = memo;
    }
}