package com.ramchris.java25;

/** JEP 506: ScopedValue - immutable, thread-safe alternative to ThreadLocal. */
public class ScopedValuesExample {

    static final ScopedValue<String> USER = ScopedValue.newInstance();

    static String greet() {
        return "Hello, " + (USER.isBound() ? USER.get() : "anonymous");
    }

    public static void demo() {
        String result = ScopedValue.where(USER, "Ramkumar").call(ScopedValuesExample::greet);
        System.out.println("[JEP 506] " + result);
        System.out.println("[JEP 506] Outside scope: " + greet());
    }

    static void main() {
        ScopedValuesExample.demo();
    }
}
