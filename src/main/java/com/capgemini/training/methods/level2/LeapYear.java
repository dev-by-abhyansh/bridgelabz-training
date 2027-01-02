package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class LeapYear {
 static boolean isLeapYear(int y){return y>=1582&&y%4==0&&(y%100!=0||y%400==0);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Year: ");int y=s.nextInt();System.out.println(isLeapYear(y)?"Leap Year":"Not a Leap Year");}
}
