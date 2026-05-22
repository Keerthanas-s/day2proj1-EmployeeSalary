package com.day2proj1.models;

public class ParttimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public ParttimeEmployee(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {       // ✅ must be 'double' not 'int'
        return hoursWorked * hourlyRate;
    }

    @Override
    public String toString() {
        return "ParttimeEmployee: " + name +
               " | Hours: " + hoursWorked +
               " | Rate: " + hourlyRate +
               " | Salary: " + calculateSalary();
    }
}