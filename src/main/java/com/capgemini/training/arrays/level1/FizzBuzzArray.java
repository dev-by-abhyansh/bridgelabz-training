package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Stores FizzBuzz values from zero through the entered positive integer. */
public class FizzBuzzArray {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); System.out.print("Enter a positive integer: "); int number=input.nextInt();
  if(number<=0){System.err.println("Invalid input.");input.close();return;}
  // Store FizzBuzz replacements or the number itself.
  String[] results=new String[number+1];
  for(int i=0;i<results.length;i++){
   if(i%3==0&&i%5==0) results[i]="FizzBuzz";
   else if(i%3==0) results[i]="Fizz";
   else if(i%5==0) results[i]="Buzz";
   else results[i]=String.valueOf(i);
  }
  // Display each stored result with its position.
  for(int i=0;i<results.length;i++) System.out.println("Position "+(i+1)+" = "+results[i]);
  input.close();
 }
}
