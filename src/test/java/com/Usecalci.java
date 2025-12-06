package com;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class Usecalci {
    Calci c = new Calci();

    @Before
    public void before() {
        System.out.println(" Test is going to start");
    }

    @Test
    public void addition() {
         System.out.println(c.add()); // calling void method from Calci
    }

    @Test
    public void subtraction() {
      System.out.println(c.subtract(12,0));
    }

    @Test
    public void multiplication() {
       System.out.println(c.multiply());
    }

    @Test
    public void division() {
       System.out.println(c.divide(12, 2));
    }

    @After
    public void after() {
        System.out.println("Test successfully passed");
    }
}
