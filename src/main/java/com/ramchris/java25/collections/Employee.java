package com.ramchris.java25.collections;

import java.util.*;

public class Employee implements Comparable<Employee> {
    private final String name;
    private final int age;
    private final double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName()   { return name; }
    public int getAge()       { return age; }
    public double getSalary() { return salary; }

    // Natural ordering: age ascending, then name (case-insensitive)
    @Override
    public int compareTo(Employee other) {
        int result = Integer.compare(this.age, other.age);
        if (result != 0) return result;
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return name + " (age " + age + ", $" + salary + ")";
    }

    static void main(String[] args) {
        Employee e1 = new Employee("Priya", 30, 150_000);
        Employee e2 = new Employee("Arun",  25, 120_000);
        Employee e3 = new Employee("Zoe",   30, 135_000);

        // Direct compareTo() calls
        System.out.println("e1.compareTo(e2) = " + e1.compareTo(e2)); // positive: e1 is older
        System.out.println("e2.compareTo(e1) = " + e2.compareTo(e1)); // negative
        System.out.println("e1.compareTo(e3) = " + e1.compareTo(e3)); // negative: same age, "Priya" < "Zoe"
        System.out.println("e1.compareTo(e1) = " + e1.compareTo(e1)); // 0

        // Interpreting the result
        int cmp = e1.compareTo(e2);
        if (cmp < 0)      System.out.println(e1.getName() + " comes before " + e2.getName());
        else if (cmp > 0) System.out.println(e1.getName() + " comes after " + e2.getName());
        else              System.out.println("Same order");

        // compareTo() is used implicitly when sorting
        List<Employee> list = new ArrayList<>(List.of(e1, e2, e3));
        Collections.sort(list);
        list.forEach(System.out::println);
    }
}