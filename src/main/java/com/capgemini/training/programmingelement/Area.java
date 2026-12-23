package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class Area
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double pie=3.14;
        System.out.println("Enter the radius of the circle in centimeter: ");
        double r=sc.nextDouble();
        double area=pie*r*r;
        System.out.println("The area of the circle is = "+area+" cm square");
        sc.close();
    }
}