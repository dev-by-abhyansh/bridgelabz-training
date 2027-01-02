package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class TrigonometricFunctions {
 static double[] calculate(double angle){double r=Math.toRadians(angle);return new double[]{Math.sin(r),Math.cos(r),Math.tan(r)};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Angle in degrees: ");double[] a=calculate(s.nextDouble());System.out.printf("Sine: %.4f%nCosine: %.4f%nTangent: %.4f%n",a[0],a[1],a[2]);}
}
