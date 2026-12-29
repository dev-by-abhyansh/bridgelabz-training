package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Stores and displays a multiplication table. */
public class MultiplicationTable {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); System.out.print("Enter a number: "); int number=input.nextInt();
  // Store products from one to ten.
  int[] results=new int[10];
  for(int i=0;i<results.length;i++) results[i]=number*(i+1);
  // Display the table.
  for(int i=0;i<results.length;i++) System.out.println(number+" * "+(i+1)+" = "+results[i]);
  input.close();
 }
}
