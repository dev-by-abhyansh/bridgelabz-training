package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class WordLengths {
    static String[] split(String s) { return s.trim().isEmpty() ? new String[0] : s.trim().split("\\s+"); }
    static int count(String s) { int n=0; for (int i=0;i<s.length();i++) n++; return n; }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); System.out.print("Sentence: "); String s=sc.nextLine();
        String[] words=split(s); System.out.printf("%-20s %s%n","Word","Length");
        for(String w:words) System.out.printf("%-20s %d%n",w,count(w));
    }
}
