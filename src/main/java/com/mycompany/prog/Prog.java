/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog;

/**
 *
 * @author Student
 */
public class Prog {

    public static void main(String[] args) {
        double num1=10;
        double num2=14;
        
        System.out.println(Add(num1,num2));
        System.out.println(+Subtract(num1,num2));
        System.out.println(+Multiply(num1,num2));
        System.out.println(+Divide(num1,num2));
    }
    public static double Add(double a, double b){
        double Sum=a+b;
        return Sum;
    }
     public static double Subtract(double a, double b){
        double Diff=a-b;
        return Diff;
    }
      public static double Multiply(double a, double b){
        double Mult=a*b;
        return Mult;
    }
       public static double Divide(double a, double b){
        double Div=a/b;
        return Div;
       }
}