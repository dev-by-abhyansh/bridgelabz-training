package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class TeamBMI {
 static double bmi(double w,double cm){double m=cm/100;return w/(m*m);}
 static String status(double b){return b<18.5?"Underweight":b<25?"Normal":b<30?"Overweight":"Obese";}
 public static void main(String[] args){Scanner s=new Scanner(System.in);double[][] p=new double[10][3];for(int i=0;i<10;i++){System.out.print("Weight(kg), height(cm): ");p[i][0]=s.nextDouble();p[i][1]=s.nextDouble();if(p[i][0]<=0||p[i][1]<=0){System.out.println("Invalid measurement");return;}p[i][2]=bmi(p[i][0],p[i][1]);}System.out.println("Person\tHeight\tWeight\tBMI\tStatus");for(int i=0;i<10;i++)System.out.printf("%d\t%.1f\t%.1f\t%.2f\t%s%n",i+1,p[i][1],p[i][0],p[i][2],status(p[i][2]));}
}
