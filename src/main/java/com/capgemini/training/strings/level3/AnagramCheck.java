package com.capgemini.training.strings.level3;
import java.util.Arrays;
import java.util.Scanner;
public class AnagramCheck {
    static boolean anagram(String a,String b){
        a=a.replaceAll("\\s+","").toLowerCase();b=b.replaceAll("\\s+","").toLowerCase();if(a.length()!=b.length())return false;
        int[] f=new int[65536];for(int i=0;i<a.length();i++){f[a.charAt(i)]++;f[b.charAt(i)]--;}
        for(int n:f)if(n!=0)return false;return true;
    }
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("First text: ");String a=sc.nextLine();System.out.print("Second text: ");String b=sc.nextLine();System.out.println("Anagrams: "+anagram(a,b));}
}
