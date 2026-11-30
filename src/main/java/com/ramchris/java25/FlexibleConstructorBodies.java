package com.ramchris.java25;

/** JEP 513: statements are allowed before super(...) / this(...). */
public class FlexibleConstructorBodies {

    static class Person {
        final String name;
        Person(String name) { this.name = name; }
    }

    static class Employee extends Person {
        final int age;

        Employee(String name, int age) {
            if (age < 18) {                       // validate BEFORE calling super
                throw new IllegalArgumentException("age must be >= 18");
            }
            String normalized = name.strip();
            super(normalized);
            this.age = age;
        }
    }

    public static void demo() {
        var e = new Employee("  Ram  ", 30);
        System.out.println("[JEP 513] Employee: " + e.name + ", " + e.age);
    }
}
