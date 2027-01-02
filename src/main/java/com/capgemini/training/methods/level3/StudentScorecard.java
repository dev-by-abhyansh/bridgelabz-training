package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class StudentScorecard {
 static int[][] scores(int n){int[][] a=new int[n][3];for(int i=0;i<n;i++)for(int j=0;j<3;j++)a[i][j]=(int)(Math.random()*100);return a;}
 static double[][] results(int[][] a){double[][] r=new double[a.length][3];for(int i=0;i<a.length;i++){int total=a[i][0]+a[i][1]+a[i][2];r[i][0]=total;r[i][1]=Math.round(total/3.0*100)/100.0;r[i][2]=Math.round(total/3.0*100)/100.0;}return r;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Students: ");int n=s.nextInt();if(n<=0){System.out.println("Invalid");return;}int[][] a=scores(n);double[][] r=results(a);System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");for(int i=0;i<n;i++)System.out.printf("%d\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f%%%n",i+1,a[i][0],a[i][1],a[i][2],r[i][0],r[i][1],r[i][2]);}
}
