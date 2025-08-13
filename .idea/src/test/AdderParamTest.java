package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)

public class AdderParamTest {


    private int a;
    private int b;
    private int expected;


    public AdderParamTest(int a, int b, int expected) {
        this.a = a;
        this.b = b;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {1, 2, 3},
                {2, 3, 5},
                {3, 4, 7}
        });
    }


    @Test
    public void testAddition() {
        Adder adder = new Adder();
        assertEquals(expected, adder.calculate(a, b));
    }
}
