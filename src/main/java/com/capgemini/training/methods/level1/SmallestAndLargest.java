package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class SmallestAndLargest {
 static int[] findSmallestAndLargest(int a,int b,int c){return new int[]{Math.min(a,Math.min(b,c)),Math.max(a,Math.max(b,c))};}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Three numbers: ");int[] r=findSmallestAndLargest(s.nextInt(),s.nextInt(),s.nextInt());System.out.println("Smallest: "+r[0]+"\nLargest: "+r[1]);}
}
