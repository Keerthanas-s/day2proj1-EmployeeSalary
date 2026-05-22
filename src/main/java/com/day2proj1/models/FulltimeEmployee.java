package com.day2proj1.models;

import com.day2proj1.interfaces.Taxable;

public class FulltimeEmployee extends Employee implements Taxable {
    private double monthlySalary;

    public FulltimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public double calculateTax() {
        return monthlySalary * TAX_RATE;
    }

    @Override
    public String toString() {
        return "FulltimeEmployee: " + name +
               " | Salary: " + calculateSalary() +
               " | Tax: " + calculateTax();
    }
}