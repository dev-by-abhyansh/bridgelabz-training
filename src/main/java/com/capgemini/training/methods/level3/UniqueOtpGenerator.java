package com.capgemini.training.methods.level3;
import java.util.HashSet;import java.util.Set;
public class UniqueOtpGenerator {
 static int generateOtp(){return (int)(Math.random()*900000)+100000;}
 static boolean unique(int[] a){Set<Integer> set=new HashSet<>();for(int x:a)if(!set.add(x))return false;return true;}
 public static void main(String[] args){int[] a=new int[10];do{for(int i=0;i<a.length;i++)a[i]=generateOtp();}while(!unique(a));for(int i=0;i<a.length;i++)System.out.println("OTP "+(i+1)+": "+a[i]);}
}
