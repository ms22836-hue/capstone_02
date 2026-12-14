package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ViolationRepository extends JpaRepository<Violation, Integer> {

    @Query("SELECT v FROM Violation v WHERE v.employee_id = :employeeId")
    List<Violation> findByEmployeeId(@Param("employeeId") Integer employeeId);
}
