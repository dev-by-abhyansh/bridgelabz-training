package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class FactorAnalysis {
 static int[] factors(int n){int c=0;for(int i=1;i<=n;i++)if(n%i==0)c++;int[] a=new int[c];int k=0;for(int i=1;i<=n;i++)if(n%i==0)a[k++]=i;return a;}
 static long sum(int[] a){long s=0;for(int x:a)s+=x;return s;}
 static long product(int[] a){long p=1;for(int x:a)p*=x;return p;}
 static long squareSum(int[] a){long s=0;for(int x:a)s+=(long)Math.pow(x,2);return s;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Positive number: ");int n=s.nextInt();if(n<=0){System.out.println("Invalid");return;}int[] a=factors(n);System.out.println(java.util.Arrays.toString(a)+"\nSum: "+sum(a)+"\nProduct: "+product(a)+"\nSquare sum: "+squareSum(a));}
}
