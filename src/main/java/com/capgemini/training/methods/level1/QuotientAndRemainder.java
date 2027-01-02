package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class QuotientAndRemainder {
 static int[] findRemainderAndQuotient(int n,int d){return new int[]{n%d,n/d};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Number and divisor: ");int n=s.nextInt(),d=s.nextInt();if(d==0){System.out.println("Divisor cannot be zero");return;}int[] r=findRemainderAndQuotient(n,d);System.out.println("Quotient: "+r[1]+"\nRemainder: "+r[0]);}
}
