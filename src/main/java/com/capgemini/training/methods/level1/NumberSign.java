package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class NumberSign {
 static int checkNumber(int n){return Integer.compare(n,0);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Number: ");int n=s.nextInt();int r=checkNumber(n);System.out.println(r>0?"Positive":r<0?"Negative":"Zero");}
}
