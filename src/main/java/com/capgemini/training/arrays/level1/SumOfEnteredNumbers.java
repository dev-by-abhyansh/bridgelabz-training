package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Stores up to ten positive values and calculates their sum. */
public class SumOfEnteredNumbers {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); double[] values=new double[10]; int index=0;
  // Read until zero, a negative value, or the array is full.
  while(index<values.length){
   System.out.print("Enter positive number (0 or negative to stop): "); double value=input.nextDouble();
   if(value<=0) break;
   values[index++]=value;
  }
  // Display stored values and calculate the total.
  double total=0;
  for(int i=0;i<index;i++){System.out.println(values[i]);total+=values[i];}
  System.out.println("Sum = "+total); input.close();
 }
}
