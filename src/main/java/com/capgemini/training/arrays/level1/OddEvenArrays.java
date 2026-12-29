package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Separates odd and even numbers from one to the entered limit. */
public class OddEvenArrays {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); System.out.print("Enter a natural number: "); int number=input.nextInt();
  if(number<=0){System.err.println("Invalid input.");input.close();return;}
  // Allocate arrays and track their populated positions.
  int size=number/2+1; int[] odd=new int[size], even=new int[size]; int oi=0,ei=0;
  // Separate values into the arrays.
  for(int i=1;i<=number;i++) if(i%2==0) even[ei++]=i; else odd[oi++]=i;
  // Display populated values only.
  System.out.print("Odd: "); for(int i=0;i<oi;i++) System.out.print(odd[i]+" ");
  System.out.print("\nEven: "); for(int i=0;i<ei;i++) System.out.print(even[i]+" ");
  System.out.println(); input.close();
 }
}
