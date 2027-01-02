package com.capgemini.training.methods.level2;
public class DistanceConverter {
 static double yardsToFeet(double x){return x*3;} static double feetToYards(double x){return x*0.333333;}
 static double metersToInches(double x){return x*39.3701;} static double inchesToMeters(double x){return x*0.0254;}
 static double inchesToCentimeters(double x){return x*2.54;}
 public static void main(String[] args){System.out.println(yardsToFeet(5));System.out.println(feetToYards(15));System.out.println(metersToInches(2));System.out.println(inchesToMeters(10));System.out.println(inchesToCentimeters(10));}
}
