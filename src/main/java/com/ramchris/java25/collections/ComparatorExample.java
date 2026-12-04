package com.ramchris.java25.collections;

import java.util.*;

public class ComparatorExample {
    record Employee(String name, String dept, int age, double salary) {}

    static void main(String[] args) {
        List<Employee> staff = new ArrayList<>(List.of(
                new Employee("Priya",  "Eng",   30, 150_000),
                new Employee("arun",   "Eng",   25, 120_000),
                new Employee("Meera",  "Sales", 41, 110_000),
                new Employee("Kumar",  "Sales", 35, 110_000),
                new Employee("Zoe",    "Eng",   30, 135_000)
        ));

        // 1. Single key (method reference)
        staff.sort(Comparator.comparingInt(Employee::age));
        System.out.println("By age: " + staff);

        // 2. Multi-key: dept, then salary descending, then name (case-insensitive)
        Comparator<Employee> cmp = Comparator
                .comparing(Employee::dept)
                .thenComparing(Employee::salary, Comparator.reverseOrder())
                .thenComparing(Employee::name, String.CASE_INSENSITIVE_ORDER);
        staff.sort(cmp);
        staff.forEach(System.out::println);

        // 3. Null-safe ordering
        List<String> names = Arrays.asList("bob", null, "Alice");
        names.sort(Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
        System.out.println(names);   // [Alice, bob, null]

        // 4. Classic lambda / explicit compare
        Comparator<Employee> byName = (a, b) -> a.name().compareToIgnoreCase(b.name());
        System.out.println(Collections.max(staff, byName));

        // 5. Streams
        System.out.println(staff.stream().sorted(cmp.reversed()).map(Employee::name).toList());
    }
}