package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class NumberCheckerHarshadFrequency {
 static int[] digits(int n){String s=""+n;int[] a=new int[s.length()];for(int i=0;i<a.length;i++)a[i]=s.charAt(i)-'0';return a;}
 static int sum(int[] a){int s=0;for(int x:a)s+=x;return s;} static double squareSum(int[] a){double s=0;for(int x:a)s+=Math.pow(x,2);return s;}
 static boolean harshad(int n,int[] a){return n>0&&n%sum(a)==0;}
 static int[][] frequency(int[] a){int[][] f=new int[10][2];for(int i=0;i<10;i++)f[i][0]=i;for(int x:a)f[x][1]++;return f;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Positive number: ");int n=s.nextInt();if(n<=0){System.out.println("Invalid");return;}int[] a=digits(n);System.out.println("Digit sum: "+sum(a)+"\nSquare sum: "+squareSum(a)+"\nHarshad: "+harshad(n,a));for(int[] r:frequency(a))if(r[1]>0)System.out.println(r[0]+": "+r[1]);}
}
