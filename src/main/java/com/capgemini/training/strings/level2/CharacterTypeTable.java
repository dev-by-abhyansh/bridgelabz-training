package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class CharacterTypeTable {
    static String type(char c) {
        c=Character.toLowerCase(c);
        if(c<'a'||c>'z') return "Not a Letter";
        return "aeiou".indexOf(c)>=0 ? "Vowel" : "Consonant";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); System.out.print("Text: "); String s=sc.nextLine();
        System.out.printf("%-12s %s%n","Character","Type");
        for(int i=0;i<s.length();i++) System.out.printf("%-12s %s%n",s.charAt(i),type(s.charAt(i)));
    }
}
