package com.capgemini.training.methods.level2;
import java.util.Scanner;
public class StudentVoteChecker {
 boolean canStudentVote(int age){return age>=18;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);StudentVoteChecker c=new StudentVoteChecker();for(int i=1;i<=10;i++){System.out.print("Student "+i+" age: ");int age=s.nextInt();System.out.println(age<0?"Invalid age":c.canStudentVote(age)?"Can vote":"Cannot vote");}}
}
