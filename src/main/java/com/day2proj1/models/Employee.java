package com.day2proj1.models;

public abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee: " + name + " | Salary: " + calculateSalary();
    }
}
