package com.capgemini.training.arrays.level1;
import java.util.Scanner;
/** Copies a matrix into a one-dimensional array in row-major order. */
public class TwoDArrayToOneDArray {
 public static void main(String[] args) {
  Scanner input=new Scanner(System.in);
  // Read and validate dimensions.
  System.out.print("Rows: "); int rows=input.nextInt(); System.out.print("Columns: "); int columns=input.nextInt();
  if(rows<=0||columns<=0){System.err.println("Dimensions must be positive.");input.close();return;}
  // Read matrix elements.
  int[][] matrix=new int[rows][columns];
  for(int i=0;i<matrix.length;i++) for(int j=0;j<matrix[i].length;j++) matrix[i][j]=input.nextInt();
  // Copy matrix elements into a one-dimensional array.
  int[] array=new int[rows*columns]; int index=0;
  for(int i=0;i<matrix.length;i++) for(int j=0;j<matrix[i].length;j++) array[index++]=matrix[i][j];
  // Display the resulting array.
  System.out.print("1D array: "); for(int value:array) System.out.print(value+" ");
  System.out.println(); input.close();
 }
}
