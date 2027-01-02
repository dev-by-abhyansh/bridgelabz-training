package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class ShortestAndLongestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); System.out.print("Sentence: "); String s=sc.nextLine().trim();
        if(s.isEmpty()){System.out.println("No words");return;}
        String shortest="",longest="";
        for(String w:s.split("\\s+")) {
            if(shortest.isEmpty()||w.length()<shortest.length()) shortest=w;
            if(w.length()>longest.length()) longest=w;
        }
        System.out.println("Shortest: "+shortest+" ("+shortest.length()+")");
        System.out.println("Longest: "+longest+" ("+longest.length()+")");
    }
}
