package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class TriangularParkRounds {
 static double rounds(double a,double b,double c){return 5000/(a+b+c);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Three sides in metres: ");double a=s.nextDouble(),b=s.nextDouble(),c=s.nextDouble();if(a<=0||b<=0||c<=0||a+b<=c||a+c<=b||b+c<=a){System.out.println("Invalid triangle");return;}System.out.printf("Rounds: %.2f%n",rounds(a,b,c));}
}
