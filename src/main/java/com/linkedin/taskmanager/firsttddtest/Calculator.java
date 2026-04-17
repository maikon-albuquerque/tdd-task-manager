package com.linkedin.taskmanager.firsttddtest;

public class Calculator {

    public double divide(double a, double b){
        double result = 0;
        if(b == 0){
            throw new ArithmeticException("Cannot divide by 0.");
        } else {
            return a/b;
        }
    }
}
