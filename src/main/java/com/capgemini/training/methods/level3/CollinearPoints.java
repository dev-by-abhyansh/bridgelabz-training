package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class CollinearPoints {
 static boolean collinearBySlope(double x1,double y1,double x2,double y2,double x3,double y3){return Math.abs((x2-x1)*(y3-y1)-(y2-y1)*(x3-x1))<1e-9;}
 static double area(double x1,double y1,double x2,double y2,double x3,double y3){return Math.abs(0.5*(x1*(y2-y3)+x2*(y3-y1)+x3*(y1-y2)));}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("x1 y1 x2 y2 x3 y3: ");double x1=s.nextDouble(),y1=s.nextDouble(),x2=s.nextDouble(),y2=s.nextDouble(),x3=s.nextDouble(),y3=s.nextDouble();double a=area(x1,y1,x2,y2,x3,y3);System.out.println("Collinear by slope: "+collinearBySlope(x1,y1,x2,y2,x3,y3)+"\nArea: "+a+"\nCollinear by area: "+(a<1e-9));}
}
