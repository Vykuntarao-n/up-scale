package org.example.basic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecursionTest {

    @Test
    void calculateFactorial(){
        assertEquals(1, Recursion.calculateFactorial(0));
        assertEquals(1, Recursion.calculateFactorial(1));
        assertEquals(2, Recursion.calculateFactorial(2));
        assertEquals(6, Recursion.calculateFactorial(3));
        assertEquals(24, Recursion.calculateFactorial(4));
        assertEquals(120, Recursion.calculateFactorial(5));
    }

    @Test
    void sum(){
        assertEquals(1 , Recursion.sum(1,1));
        assertEquals(3 , Recursion.sum(1,2));
        assertEquals(6 , Recursion.sum(1,3));
        assertEquals(10 , Recursion.sum(1,4));
        assertEquals(15 , Recursion.sum(1,5));
        assertEquals(21 , Recursion.sum(1,6));
        assertEquals(28 , Recursion.sum(1,7));
        assertEquals(36 , Recursion.sum(1,8));
        assertEquals(45 , Recursion.sum(1,9));
        assertEquals(55 , Recursion.sum(1,10));
    }

    @Test
    void fibonacci(){
        assertEquals(0 , Recursion.fibonacci(0));
        assertEquals(1 , Recursion.fibonacci(1));
        assertEquals(1 , Recursion.fibonacci(2));
        assertEquals(2 , Recursion.fibonacci(3));
        assertEquals(3 , Recursion.fibonacci(4));
        assertEquals(5 , Recursion.fibonacci(5));
        assertEquals(8 , Recursion.fibonacci(6));
        assertEquals(13 , Recursion.fibonacci(7));
        assertEquals(21 , Recursion.fibonacci(8));
    }

}