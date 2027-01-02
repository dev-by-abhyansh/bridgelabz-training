package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class PalindromeMethods {
    static boolean iterative(String s){for(int i=0,j=s.length()-1;i<j;i++,j--)if(s.charAt(i)!=s.charAt(j))return false;return true;}
    static boolean recursive(String s,int i,int j){if(i>=j)return true;if(s.charAt(i)!=s.charAt(j))return false;return recursive(s,i+1,j-1);}
    static char[] reverse(String s){char[] a=new char[s.length()];for(int i=0;i<s.length();i++)a[i]=s.charAt(s.length()-1-i);return a;}
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Text: ");String s=sc.nextLine();System.out.println("Iterative: "+iterative(s));System.out.println("Recursive: "+recursive(s,0,s.length()-1));System.out.println("Array comparison: "+java.util.Arrays.equals(s.toCharArray(),reverse(s)));}
}
