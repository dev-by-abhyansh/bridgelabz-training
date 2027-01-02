package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class MaximumHandshakesAlternative {
 static long calculateHandshakes(int n){return (long)n*(n-1)/2;}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Students: ");int n=s.nextInt();if(n<0){System.out.println("Invalid input");return;}System.out.println("Possible handshakes: "+calculateHandshakes(n));}
}
