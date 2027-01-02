package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class BMITeam {
    static String status(double bmi){if(bmi<18.5)return "Underweight";if(bmi<25)return "Normal";if(bmi<30)return "Overweight";return "Obese";}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);double[][] data=new double[10][2];
        for(int i=0;i<10;i++){System.out.print("Weight (kg), height (cm) for person "+(i+1)+": ");data[i][0]=sc.nextDouble();data[i][1]=sc.nextDouble();}
        System.out.printf("%-8s %10s %10s %10s %s%n","Person","Weight","Height","BMI","Status");
        for(int i=0;i<10;i++){double bmi=data[i][0]/Math.pow(data[i][1]/100,2);System.out.printf("%-8d %10.2f %10.2f %10.2f %s%n",i+1,data[i][0],data[i][1],bmi,status(bmi));}
    }
}
