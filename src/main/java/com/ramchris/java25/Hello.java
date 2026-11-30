package com.ramchris.java25;

import java.util.List;

public class Hello {
    static void main() {
        String name = IO.readln("Name? ");
        IO.println("Hello, " + name);
        IO.println(List.of(1, 2, 3).stream().map(i -> i * 2).toList());
    }
}
