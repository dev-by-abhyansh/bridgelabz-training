package com.capgemini.training.methods.level1;
import java.util.Scanner;
public class WindChill {
 static double calculateWindChill(double t,double v){return 35.74+0.6215*t+(0.4275*t-35.75)*Math.pow(v,0.16);}
 public static void main(String[] args){Scanner s=new Scanner(System.in);System.out.print("Temperature (F) and wind speed (mph): ");double t=s.nextDouble(),v=s.nextDouble();if(t>50||v<=0){System.out.println("Use temperature <= 50 F and positive wind speed");return;}System.out.printf("Wind chill: %.2f F%n",calculateWindChill(t,v));}
}
