package com.capgemini.training.methods.level1;
public class SpringSeason {
 static boolean isSpringSeason(int m,int d){return (m==3&&d>=20)||(m==4)||(m==5)||(m==6&&d<=20);}
 public static void main(String[] args){if(args.length<2){System.out.println("Usage: SpringSeason <month> <day>");return;}int m=Integer.parseInt(args[0]),d=Integer.parseInt(args[1]);System.out.println(isSpringSeason(m,d)?"Its a Spring Season":"Not a Spring Season");}
}
