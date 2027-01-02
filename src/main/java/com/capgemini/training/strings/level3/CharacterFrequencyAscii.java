package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class CharacterFrequencyAscii {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);System.out.print("Text: ");String s=sc.nextLine();int[] f=new int[256];
        for(int i=0;i<s.length();i++)if(s.charAt(i)<256)f[s.charAt(i)]++;
        for(int i=0;i<256;i++)if(f[i]>0)System.out.println("'"+(char)i+"' : "+f[i]);
    }
}
