package org.example.basic;

public class Recursion {

    public static int calculateFactorial(int i){
        if(i == 0 ){
            return 1 ;
        } else{
            return i * calculateFactorial(i-1);
        }
    }

    public static int sum(int start , int end){
        if(end > start) {
            return end + sum(start ,end-1);
        } else {
            return end ;
        }
    }

    public static int fibonacci(int sequence){
        if (sequence == 0 ){
            return 0 ;
        } if(sequence ==1) {
            return 1 ;
        } else {
           return fibonacci(sequence -1) + fibonacci(sequence-2) ;
        }
    }

    static void main() {
        int n = 0;
        IO.println("Factorial of " + n + " is : " +   calculateFactorial(n));
        IO.println("Sum of 1 one to start 10 : " +   sum(1,10));
    }

}
