package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Checks voting eligibility for ten students. */
public class VotingEligibility {
 public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
  int[] ages = new int[10];
  // Read ten ages.
  for (int i=0; i<ages.length; i++) { System.out.print("Age of student "+(i+1)+": "); ages[i]=input.nextInt(); }
  // Check each student's eligibility.
  for (int age : ages) {
   if (age<0) System.out.println("Invalid age: "+age);
   else if (age>=18) System.out.println("Age "+age+": can vote.");
   else System.out.println("Age "+age+": cannot vote.");
  }
  input.close();
 }
}
