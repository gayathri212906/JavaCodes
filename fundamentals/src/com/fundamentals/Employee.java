package com.fundamentals;

public class Employee {

    int eid;
    String eName;
    float salary;

    // calculate base salary
    float calculateSalary() {
        return salary;
    }

    // add 20% bonus
    float bonus(float salary) {
        return salary + (salary * 0.20f);
    }

    // void method to print employee details (print statements written once)
     void printDetails(float finalSalary) {
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Name: " + eName);
        System.out.println("Final Salary (with 20% Bonus): " + finalSalary);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        // Employee 1
        Employee emp1 = new Employee();
        emp1.eid = 101;
        emp1.eName = "Gayathri";
        emp1.salary = 25000;

        float baseSalary1 = emp1.calculateSalary();
        float finalSalary1 = emp1.bonus(baseSalary1);
        emp1.printDetails(finalSalary1);

        // Employee 2
        Employee emp2 = new Employee();
        emp2.eid = 102;
        emp2.eName = "Vamshi";
        emp2.salary = 30000;

        float baseSalary2 = emp2.calculateSalary();
        float finalSalary2 = emp2.bonus(baseSalary2);
        emp2.printDetails(finalSalary2);
    }
}