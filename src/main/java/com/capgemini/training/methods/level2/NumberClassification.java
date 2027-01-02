package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class NumberClassification {
 static boolean isPositive(int n){return n>0;} static boolean isEven(int n){return n%2==0;} static int compare(int a,int b){return Integer.compare(a,b);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);int[] a=new int[5];for(int i=0;i<5;i++){System.out.print("Number: ");a[i]=s.nextInt();System.out.println(a[i]<0?"Negative":a[i]==0?"Zero":"Positive "+(isEven(a[i])?"Even":"Odd"));}int c=compare(a[0],a[4]);System.out.println(c==0?"First equals last":c>0?"First greater":"First less");}
}
