package com.ramchris.java25.streams;

public class Employee {
    private int empNumber;
    private String name;
    private Double salary;
    private int eptNumber;

    public Employee(int empNumber, String name, Double salary) {
        this.empNumber = empNumber;
        this.name = name;
        this.salary = salary;
    }

    public int getEmpNumber() {
        return empNumber;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public int getEptNumber() {
        return eptNumber;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empNumber=" + empNumber +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
