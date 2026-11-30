package com.ramchris.java25;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeaturesTest {
    @Test
    void flexibleConstructorValidatesBeforeSuper() {
        assertThrows(IllegalArgumentException.class,
                () -> new FlexibleConstructorBodies.Employee("x", 10));
        assertEquals("Ram", new FlexibleConstructorBodies.Employee(" Ram ", 20).name);
    }

    @Test
    void scopedValueBinding() {
        assertEquals("Hello, anonymous", ScopedValuesExample.greet());
        assertEquals("Hello, A", ScopedValue.where(ScopedValuesExample.USER, "A")
                .call(ScopedValuesExample::greet));
    }
}
