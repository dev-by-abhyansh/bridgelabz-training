package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class SimpleInterest {
 static double calculateSimpleInterest(double p,double r,double t){return p*r*t/100;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Principal, rate, time: ");double p=s.nextDouble(),r=s.nextDouble(),t=s.nextDouble();System.out.println("Simple Interest: "+calculateSimpleInterest(p,r,t));}
}
