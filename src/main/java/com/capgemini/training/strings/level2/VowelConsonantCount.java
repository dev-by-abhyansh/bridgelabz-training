package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class VowelConsonantCount {
    static int[] count(String s) {
        int vowels=0, consonants=0;
        for(int i=0;i<s.length();i++) {
            char c=Character.toLowerCase(s.charAt(i));
            if(c>='a'&&c<='z') { if("aeiou".indexOf(c)>=0) vowels++; else consonants++; }
        }
        return new int[]{vowels,consonants};
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); System.out.print("Text: "); int[] r=count(sc.nextLine());
        System.out.println("Vowels: "+r[0]+"\nConsonants: "+r[1]);
    }
}
