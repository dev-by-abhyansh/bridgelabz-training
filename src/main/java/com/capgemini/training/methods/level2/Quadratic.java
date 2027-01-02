package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class Quadratic {
 static double[] roots(double a,double b,double c){if(a==0)return new double[0];double d=b*b-4*a*c;if(d<0)return new double[0];if(d==0)return new double[]{-b/(2*a)};return new double[]{(-b+Math.sqrt(d))/(2*a),(-b-Math.sqrt(d))/(2*a)};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("a b c: ");double a=s.nextDouble(),b=s.nextDouble(),c=s.nextDouble();double[] r=roots(a,b,c);if(a==0)System.out.println("Not quadratic");else if(r.length==0)System.out.println("No real roots");else for(int i=0;i<r.length;i++)System.out.println("Root "+(i+1)+": "+r[i]);}
}
