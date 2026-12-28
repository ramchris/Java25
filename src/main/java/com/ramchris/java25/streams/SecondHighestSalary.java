package com.ramchris.java25.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondHighestSalary {
    static void main() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 85000.0),
                new Employee(2, "Bob", 120000.0),
                new Employee(3, "Carol", 120000.0),
                new Employee(4, "Dave", 95000.0),
                new Employee(5, "Eve", 70000.0)
        );

        findSecondHighest(employees).ifPresentOrElse(
                e -> IO.println(e.getName() + " - " + e.getSalary()),
                () -> System.out.println("No second highest salary found")
        );
    }

    static Optional<Employee> findSecondHighest(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return Optional.empty();
        }

        Employee first = null, second = null;

        for (Employee e : employees) {
            if (e == null) continue;   // skip null entries

            if (first == null || e.getSalary() > first.getSalary()) {
                second = first;
                first = e;
            } else if (e.getSalary() < first.getSalary()
                    && (second == null || e.getSalary() > second.getSalary())) {
                second = e;
            }
        }
        return Optional.ofNullable(second);
    }
}