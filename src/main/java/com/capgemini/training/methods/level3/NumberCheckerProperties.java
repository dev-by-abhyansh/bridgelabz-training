package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class NumberCheckerProperties {
 static int[] digits(int n){String s=String.valueOf(n);int[] a=new int[s.length()];for(int i=0;i<a.length;i++)a[i]=s.charAt(i)-'0';return a;}
 static boolean duck(int[] a){for(int x:a)if(x==0)return true;return false;}
 static boolean armstrong(int n,int[] a){long sum=0;for(int x:a)sum+=Math.pow(x,a.length);return sum==n;}
 static int[] largestTwo(int[] a){int x=Integer.MIN_VALUE,y=Integer.MIN_VALUE;for(int n:a){if(n>x){y=x;x=n;}else if(n!=x&&n>y)y=n;}return new int[]{x,y};}
 static int[] smallestTwo(int[] a){int x=Integer.MAX_VALUE,y=Integer.MAX_VALUE;for(int n:a){if(n<x){y=x;x=n;}else if(n!=x&&n<y)y=n;}return new int[]{x,y};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Non-negative number: ");int n=s.nextInt();if(n<0){System.out.println("Invalid");return;}int[] a=digits(n),hi=largestTwo(a),lo=smallestTwo(a);System.out.println("Duck: "+duck(a)+"\nArmstrong: "+armstrong(n,a)+"\nLargest/second: "+hi[0]+"/"+(hi[1]==Integer.MIN_VALUE?"N/A":hi[1])+"\nSmallest/second: "+lo[0]+"/"+(lo[1]==Integer.MAX_VALUE?"N/A":lo[1]));}
}
