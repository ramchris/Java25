package com.ramchris.java25;

import module java.base;   // JEP 511: imports all packages exported by java.base

public class ModuleImportExample {
    public static void demo() {
        List<String> langs = Stream.of("java", "python", "go")
                .map(s -> s.toUpperCase(Locale.ROOT))
                .toList();
        Map<String, Integer> lengths = new HashMap<>();
        langs.forEach(l -> lengths.put(l, l.length()));
        System.out.println("[JEP 511] " + lengths);
    }

    static void main() {
        ModuleImportExample.demo();
    }
}
