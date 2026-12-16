package com.ems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    @Test
    void testCalculateAnnualSalary() {
        Employee emp = new Employee("Ali Khan", 50_000);
        assertEquals(600_000.0, emp.calculateAnnualSalary(), 0.001);
    }

    @Test
    void testCalculateBonusBelowThreshold() {
        Employee emp = new Employee("Bilal Raza", 80_000);
        // 10% of 80,000 = 8,000
        assertEquals(8_000.0, emp.calculateBonus(), 0.001);
    }

    @Test
    void testCalculateBonusAtThreshold() {
        Employee emp = new Employee("Sara Ahmed", 100_000);
        // 15% of 100,000 = 15,000
        assertEquals(15_000.0, emp.calculateBonus(), 0.001);
    }

    @Test
    void testCalculateBonusAboveThreshold() {
        Employee emp = new Employee("Zainab Tariq", 150_000);
        // 15% of 150,000 = 22,500
        assertEquals(22_500.0, emp.calculateBonus(), 0.001);
    }

    @Test
    void testInvalidSalaryNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Invalid", -10_000));
    }

    @Test
    void testInvalidSalaryZero() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Invalid", 0));
    }

    @Test
    void testInvalidSalaryNaNAndInfinite() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Invalid", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Invalid", Double.POSITIVE_INFINITY));
    }

    @Test
    void testInvalidSalaryOnSetter() {
        Employee emp = new Employee("Valid Name", 60_000);
        assertThrows(IllegalArgumentException.class, () -> emp.setMonthlySalary(-1));
    }
}
