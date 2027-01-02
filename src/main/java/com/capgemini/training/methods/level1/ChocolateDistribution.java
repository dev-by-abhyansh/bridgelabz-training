package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class ChocolateDistribution {
 static int[] distribute(int c,int n){return new int[]{c/n,c%n};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Chocolates and children: ");int c=s.nextInt(),n=s.nextInt();if(c<0||n<=0){System.out.println("Invalid input");return;}int[] r=distribute(c,n);System.out.println("Each child: "+r[0]+"\nRemaining: "+r[1]);}
}
