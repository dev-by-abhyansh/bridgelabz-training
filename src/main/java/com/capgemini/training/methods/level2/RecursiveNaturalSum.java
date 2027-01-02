package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class RecursiveNaturalSum {
 static long recursiveSum(int n){return n==0?0:n+recursiveSum(n-1);}
 static long formulaSum(int n){return (long)n*(n+1)/2;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("n (1-10000): ");int n=s.nextInt();if(n<1||n>10000){System.out.println("Invalid");return;}long a=recursiveSum(n),b=formulaSum(n);System.out.println("Recursive: "+a+"\nFormula: "+b+"\nMatch: "+(a==b));}
}
