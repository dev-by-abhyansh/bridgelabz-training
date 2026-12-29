package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Classifies five numbers and compares the first and last. */
public class NumberClassification {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); int[] numbers=new int[5];
  // Read five numbers.
  for(int i=0;i<numbers.length;i++){System.out.print("Enter number "+(i+1)+": ");numbers[i]=input.nextInt();}
  // Classify each number.
  for(int n:numbers){
   if(n>0) System.out.println(n+" is positive and "+(n%2==0?"even.":"odd."));
   else if(n<0) System.out.println(n+" is negative.");
   else System.out.println("The number is zero.");
  }
  // Compare first and last elements.
  int first=numbers[0], last=numbers[numbers.length-1];
  if(first>last) System.out.println("First element is greater.");
  else if(first<last) System.out.println("First element is less.");
  else System.out.println("First and last elements are equal.");
  input.close();
 }
}
