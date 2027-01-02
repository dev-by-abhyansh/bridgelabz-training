package com.capgemini.training.methods.level2;
import java.util.Arrays;
public class RandomNumberStatistics {
 static int[] generate4DigitRandomArray(int n){int[] a=new int[n];for(int i=0;i<n;i++)a[i]=(int)(Math.random()*9000)+1000;return a;}
 static double[] findAverageMinMax(int[] a){long sum=0;int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;for(int x:a){sum+=x;min=Math.min(min,x);max=Math.max(max,x);}return new double[]{(double)sum/a.length,min,max};}
 public static void main(String[] args){int[] a=generate4DigitRandomArray(5);double[] r=findAverageMinMax(a);System.out.println(Arrays.toString(a));System.out.printf("Average %.2f, min %.0f, max %.0f%n",r[0],r[1],r[2]);}
}
