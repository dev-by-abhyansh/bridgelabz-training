package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int[] ages=new int[10];
        for(int i=0;i<10;i++){System.out.print("Age of student "+(i+1)+": ");ages[i]=sc.nextInt();}
        System.out.printf("%-10s %s%n","Age","Can vote");
        for(int age:ages) System.out.printf("%-10d %s%n",age,age>=18);
    }
}
