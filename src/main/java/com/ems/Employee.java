package com.ems;

/**
 * Represents an employee with a name and monthly salary,
 * providing annual salary and bonus calculations.
 */
public class Employee {

    public static final double HIGH_SALARY_THRESHOLD = 100_000.0;
    public static final double STANDARD_BONUS_RATE = 0.05; // was 0.10 public static final double HIGH_BONUS_RATE =
                                                           // 0.15;

    private String name;
    private double monthlySalary;

    /**
     * Constructs an Employee with validated name and monthly salary.
     *
     * @param name          employee full name (must be non-null and non-blank)
     * @param monthlySalary monthly salary in Rs. (must be positive and finite)
     */
    public Employee(String name, double monthlySalary) {
        setName(name);
        setMonthlySalary(monthlySalary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be null or empty.");
        }
        this.name = name.trim();
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (Double.isNaN(monthlySalary) || Double.isInfinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Monthly salary must be a positive finite number.");
        }
        this.monthlySalary = monthlySalary;
    }

    /**
     * Calculates the annual salary (12 months).
     *
     * @return annual salary in Rs.
     */
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    /**
     * Calculates the salary bonus based on monthly salary:
     * 10% for employees earning less than Rs. 100,000 per month,
     * 15% for employees earning Rs. 100,000 or more per month.
     *
     * @return bonus amount in Rs.
     */
    public double calculateBonus() {
        if (monthlySalary < HIGH_SALARY_THRESHOLD) {
            return monthlySalary * STANDARD_BONUS_RATE;
        }
        return monthlySalary * HIGH_BONUS_RATE;
    }
}
