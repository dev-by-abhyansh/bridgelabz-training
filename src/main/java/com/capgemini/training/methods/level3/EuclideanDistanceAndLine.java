package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class EuclideanDistanceAndLine {
 static double distance(double x1,double y1,double x2,double y2){return Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));}
 static double[] line(double x1,double y1,double x2,double y2){if(x1==x2)return new double[]{Double.POSITIVE_INFINITY,x1};double m=(y2-y1)/(x2-x1);return new double[]{m,y1-m*x1};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("x1 y1 x2 y2: ");double x1=s.nextDouble(),y1=s.nextDouble(),x2=s.nextDouble(),y2=s.nextDouble();System.out.println("Distance: "+distance(x1,y1,x2,y2));double[] l=line(x1,y1,x2,y2);System.out.println(x1==x2?"Line: x = "+x1:"Line: y = "+l[0]+"x + "+l[1]);}
}
