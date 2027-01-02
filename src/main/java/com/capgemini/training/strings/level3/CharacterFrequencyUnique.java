package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class CharacterFrequencyUnique {
    static char[] unique(String s){char[] a=new char[s.length()];int n=0;for(int i=0;i<s.length();i++){boolean seen=false;for(int j=0;j<n;j++)if(a[j]==s.charAt(i))seen=true;if(!seen)a[n++]=s.charAt(i);}return java.util.Arrays.copyOf(a,n);}
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Text: ");String s=sc.nextLine();for(char c:unique(s)){int count=0;for(int i=0;i<s.length();i++)if(s.charAt(i)==c)count++;System.out.println(c+" : "+count);}}
}
