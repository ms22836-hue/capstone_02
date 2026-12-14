package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class ViolationTest {
    private Violation violation;

    @BeforeEach
    void setUp() {
        // 각 @Test 실행 전 기본 데이터 준비
        violation = new Violation();
        violation.setType("Tardy");
        violation.setDate(LocalDate.of(2026, 12, 13));
        violation.setTime(LocalTime.of(9, 15));
    }

    @Test
    @DisplayName("Violation type, date, and time should be saved accurately")
    void violationBasicFieldsShouldBeSetCorrectly() {
        assertAll("violation properties",
                () -> assertEquals("Tardy", violation.getType()),
                () -> assertEquals(LocalDate.of(2026, 12, 13), violation.getDate()),
                () -> assertEquals(LocalTime.of(9, 15), violation.getTime())
        );
    }

    @Test
    @DisplayName("Optional memo should allow null initially and update properly")
    void violationMemoShouldBeOptionalAndUpdatable() {
        // 초기에는 메모가 null이어야 함
        assertNull(violation.getMemo());

        // 메모 추가 후 일치 여부 확인
        violation.setMemo("Late due to heavy traffic");
        assertEquals("Late due to heavy traffic", violation.getMemo());
    }

    @Test
    @DisplayName("Invalid date string format should throw DateTimeParseException")
    void invalidDateFormatShouldThrowException() {
        assertThrows(java.time.format.DateTimeParseException.class, () -> {
            LocalDate.parse("2026/12/13"); // yyyy-MM-dd 형식이 아니므로 예외 발생
        });
    }
}

