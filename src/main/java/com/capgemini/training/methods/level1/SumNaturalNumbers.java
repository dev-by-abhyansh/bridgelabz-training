package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class SumNaturalNumbers {
 static long sum(int n){long total=0;for(int i=1;i<=n;i++)total+=i;return total;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("n: ");int n=s.nextInt();if(n<1){System.out.println("Enter a natural number");return;}System.out.println("Sum: "+sum(n));}
}
