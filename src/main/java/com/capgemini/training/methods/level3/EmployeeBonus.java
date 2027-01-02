package com.capgemini.training.methods.level3;
public class EmployeeBonus {
 static double[][] employees(){double[][] a=new double[10][2];for(int i=0;i<10;i++){a[i][0]=(int)(Math.random()*90000)+10000;a[i][1]=(int)(Math.random()*20);}return a;}
 static double[][] bonus(double[][] a){double[][] r=new double[a.length][2];for(int i=0;i<a.length;i++){double rate=a[i][1]>5?0.05:0.02;r[i][0]=a[i][0]*(1+rate);r[i][1]=a[i][0]*rate;}return r;}
 public static void main(String[] args){double[][] a=employees(),b=bonus(a);double old=0,updated=0,total=0;System.out.println("Emp\tYears\tOld\tNew\tBonus");for(int i=0;i<a.length;i++){old+=a[i][0];updated+=b[i][0];total+=b[i][1];System.out.printf("%d\t%.0f\t%.2f\t%.2f\t%.2f%n",i+1,a[i][1],a[i][0],b[i][0],b[i][1]);}System.out.printf("TOTAL\t\t%.2f\t%.2f\t%.2f%n",old,updated,total);}
}
