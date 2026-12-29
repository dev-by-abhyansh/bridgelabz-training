package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Displays a multiplication table from six through nine. */
public class MultiplicationTableSixToNine {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); System.out.print("Enter a number: "); int number=input.nextInt();
  // Store products for multipliers six to nine.
  int[] multiplicationResult=new int[4];
  for(int i=0;i<multiplicationResult.length;i++) multiplicationResult[i]=number*(i+6);
  // Display stored products.
  for(int i=0;i<multiplicationResult.length;i++) System.out.println(number+" * "+(i+6)+" = "+multiplicationResult[i]);
  input.close();
 }
}
