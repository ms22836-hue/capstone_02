package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ViolationRepository extends JpaRepository<Violation, Integer> {
    // User 엔티티로 연결된 경우
    @Query("SELECT v FROM Violation v WHERE v.employee_id = :employeeId")
    List<Violation> findByEmployeeId(@Param("employeeId") Integer employeeId);
}
