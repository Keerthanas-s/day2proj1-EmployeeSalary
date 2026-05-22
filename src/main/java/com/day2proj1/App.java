package com.day2proj1;

import com.day2proj1.models.Employee;
import com.day2proj1.models.FulltimeEmployee;
import com.day2proj1.models.ParttimeEmployee;
import com.day2proj1.interfaces.Taxable;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new FulltimeEmployee("John",      50000));
        employees.add(new FulltimeEmployee("Akshaya",  100000));
        employees.add(new FulltimeEmployee("Yashila",   40000));
        employees.add(new FulltimeEmployee("Ragupathy", 70000));
        employees.add(new FulltimeEmployee("Kasinathan", 0));

      
        employees.add(new ParttimeEmployee("Mogana",    20, 20));
        employees.add(new ParttimeEmployee("Keerthana", 30, 25));
        employees.add(new ParttimeEmployee("Harini",    44, 30));
        employees.add(new ParttimeEmployee("Hema",      12, 30));
        employees.add(new ParttimeEmployee("Shinzoo",   40, 50));

        System.out.println("===== Employee Details =====");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        System.out.println("\n===== Tax Details (Fulltime Only) =====");
        for (Employee emp : employees) {
            if (emp instanceof Taxable) {
                Taxable taxable = (Taxable) emp;
                System.out.println(emp.getName() + " -> Tax: " + taxable.calculateTax());
            }
        }

        System.out.println("\n===== Total Payroll =====");
        double total = employees.stream()
                                .mapToDouble(Employee::calculateSalary)
                                .sum();
        System.out.println("Total Salary: " + total);
    }
}