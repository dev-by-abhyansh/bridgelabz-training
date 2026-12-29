package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Calculates the mean height of eleven football players. */
public class MeanHeightOfFootballTeam {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in); double[] heights=new double[11]; double sum=0;
  // Read and validate player heights.
  for(int i=0;i<heights.length;i++){
   System.out.print("Height of player "+(i+1)+": "); heights[i]=input.nextDouble();
   while(heights[i]<=0){System.out.print("Enter a positive height: ");heights[i]=input.nextDouble();}
   sum+=heights[i];
  }
  // Calculate and display the mean.
  System.out.println("Mean height = "+(sum/heights.length)); input.close();
 }
}
