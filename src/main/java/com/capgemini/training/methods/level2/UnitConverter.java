package com.capgemini.training.methods.level2;
public class UnitConverter {
 static double fahrenheitToCelsius(double x){return (x-32)*5/9;} static double celsiusToFahrenheit(double x){return x*9/5+32;}
 static double poundsToKilograms(double x){return x*0.453592;} static double kilogramsToPounds(double x){return x*2.20462;}
 static double gallonsToLiters(double x){return x*3.78541;} static double litersToGallons(double x){return x*0.264172;}
 public static void main(String[] args){System.out.println(fahrenheitToCelsius(98.6));System.out.println(celsiusToFahrenheit(37));System.out.println(poundsToKilograms(10));System.out.println(kilogramsToPounds(10));System.out.println(gallonsToLiters(5));System.out.println(litersToGallons(5));}
}
