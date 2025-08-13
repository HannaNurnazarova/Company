package com.example;

import org.junit.Before;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class AdderTest {

    private Adder adder;

    @BeforeClass
    public static void initOnce() {
        System.out.println("Запуск перед всеми тестами");
    }

    @AfterClass
    public static void cleanUpOnce() {
        System.out.println("Запуск после всех тестов");
    }

    @Before
    public void setUp() {
        adder = new Adder();
    }

    @After
    public void tearDown() {
        adder = null;
    }

    @Test
    public void testAddition() {
        assertEquals(5, adder.calculate(2, 3));
    }
}
    @Test(expected = ArithmeticException.class)
    public void testDivisionByZero() {
        int result = 1 / ;
    }