package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class NumberTypeChecker {
 static boolean prime(int n){if(n<2)return false;for(int i=2;i<=n/i;i++)if(n%i==0)return false;return true;}
 static int digitSum(long n){int s=0;while(n>0){s+=(int)(n%10);n/=10;}return s;}
 static boolean neon(int n){return n>=0&&digitSum((long)n*n)==n;}
 static boolean spy(int n){int s=0,p=1;do{int d=n%10;s+=d;p*=d;n/=10;}while(n>0);return s==p;}
 static boolean automorphic(int n){long sq=(long)n*n,p=10;while(p<=n)p*=10;return n>=0&&sq%p==n;}
 static boolean buzz(int n){return n>0&&(n%7==0||n%10==7);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Non-negative number: ");int n=s.nextInt();if(n<0){System.out.println("Invalid");return;}System.out.println("Prime: "+prime(n)+"\nNeon: "+neon(n)+"\nSpy: "+spy(n)+"\nAutomorphic: "+automorphic(n)+"\nBuzz: "+buzz(n));}
}
