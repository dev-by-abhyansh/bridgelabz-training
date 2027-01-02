package com.capgemini.training.methods.level3;
import java.util.Arrays;import java.util.Scanner;
public class NumberPalindromeDuck {
 static int[] digits(int n){String s=""+n;int[] a=new int[s.length()];for(int i=0;i<a.length;i++)a[i]=s.charAt(i)-'0';return a;}
 static int[] reverse(int[] a){int[] r=new int[a.length];for(int i=0;i<a.length;i++)r[i]=a[a.length-1-i];return r;}
 static boolean equal(int[] a,int[] b){return Arrays.equals(a,b);}static boolean duck(int[] a){for(int x:a)if(x==0)return true;return false;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Non-negative number: ");int n=s.nextInt();if(n<0){System.out.println("Invalid");return;}int[] a=digits(n),r=reverse(a);System.out.println("Palindrome: "+equal(a,r)+"\nDuck: "+duck(a));}
}
