package com.ram.java.v25;
import java.util.IO;
import java.util.List;

public class Hello {
    void main() {
        String name = IO.readln("Name? ");
        IO.println("Hello, " + name);
        IO.println(List.of(1, 2, 3).stream().map(i -> i * 2).toList()); // no import needed here
    }
}