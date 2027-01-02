package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class FirstNonRepeatingCharacter {
    static char find(String s){
        int[] f=new int[256];for(int i=0;i<s.length();i++)if(s.charAt(i)<256)f[s.charAt(i)]++;
        for(int i=0;i<s.length();i++)if(s.charAt(i)<256&&f[s.charAt(i)]==1)return s.charAt(i);
        return '\0';
    }
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Text: ");String s=sc.nextLine();char c=find(s);System.out.println(c=='\0'?"No non-repeating character":"First non-repeating: "+c);}
}
