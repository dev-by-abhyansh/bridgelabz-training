package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Finds factors using an array that grows when full. */
public class FactorsOfNumber {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); System.out.print("Enter a positive integer: "); int number=input.nextInt();
  if(number<=0){System.err.println("Invalid input.");input.close();return;}
  // Start with capacity ten.
  int maxFactor=10,index=0; int[] factors=new int[maxFactor];
  // Find factors and expand the array when necessary.
  for(int i=1;i<=number;i++) if(number%i==0){
   if(index==maxFactor){
    maxFactor*=2; int[] temp=new int[maxFactor];
    for(int j=0;j<factors.length;j++) temp[j]=factors[j];
    factors=temp;
   }
   factors[index++]=i;
  }
  // Display factors.
  System.out.print("Factors: "); for(int i=0;i<index;i++) System.out.print(factors[i]+" ");
  System.out.println(); input.close();
 }
}
