package com.capgemini.training.methods.level2;
public class LengthConverter {
 static double convertKmToMiles(double x){return x*0.621371;}
 static double convertMilesToKm(double x){return x*1.60934;}
 static double convertMetersToFeet(double x){return x*3.28084;}
 static double convertFeetToMeters(double x){return x*0.3048;}
 public static void main(String[] args){System.out.println(convertKmToMiles(10));System.out.println(convertMilesToKm(10));System.out.println(convertMetersToFeet(10));System.out.println(convertFeetToMeters(10));}
}
