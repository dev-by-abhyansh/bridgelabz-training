package com.capgemini.training.methods.level3;
import java.util.Scanner;
public class MonthlyCalendar {
 static String monthName(int m){String[] a={"January","February","March","April","May","June","July","August","September","October","November","December"};return a[m-1];}
 static boolean leap(int y){return y%4==0&&(y%100!=0||y%400==0);}
 static int days(int m,int y){int[] a={31,28,31,30,31,30,31,31,30,31,30,31};return m==2&&leap(y)?29:a[m-1];}
 static int firstDay(int m,int y){int y0=y-(14-m)/12,x=y0+y0/4-y0/100+y0/400,m0=m+12*((14-m)/12)-2;return (1+x+31*m0/12)%7;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Month and year: ");int m=s.nextInt(),y=s.nextInt();if(m<1||m>12||y<1){System.out.println("Invalid");return;}int start=firstDay(m,y);System.out.println(monthName(m)+" "+y+"\nSun Mon Tue Wed Thu Fri Sat");for(int i=0;i<start;i++)System.out.print("    ");for(int d=1;d<=days(m,y);d++){System.out.printf("%3d ",d);if((start+d)%7==0)System.out.println();}System.out.println();}
}
