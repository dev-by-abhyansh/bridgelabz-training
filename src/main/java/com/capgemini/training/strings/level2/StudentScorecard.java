package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class StudentScorecard {
    static String grade(double p){if(p>=80)return "A";if(p>=70)return "B";if(p>=60)return "C";if(p>=50)return "D";if(p>=40)return "E";return "R";}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);System.out.print("Number of students: ");int n=sc.nextInt();
        System.out.printf("%-8s %5s %5s %5s %6s %7s %9s %5s%n","Student","Phy","Chem","Math","Total","Average","Percent","Grade");
        for(int i=1;i<=n;i++){
            int p=sc.nextInt(),c=sc.nextInt(),m=sc.nextInt();int total=p+c+m;
            double avg=Math.round(total/3.0*100.0)/100.0,percent=Math.round(total/3.0*100.0)/100.0;
            System.out.printf("%-8d %5d %5d %5d %6d %7.2f %9.2f %5s%n",i,p,c,m,total,avg,percent,grade(percent));
        }
    }
}
