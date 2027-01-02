package com.capgemini.training.strings.level3;
import java.util.Scanner;
public class UniqueCharacters {
    static int findLength(String s){int n=0;try{while(true){s.charAt(n);n++;}}catch(StringIndexOutOfBoundsException e){}return n;}
    static char[] unique(String s){
        char[] temp=new char[findLength(s)];int n=0;
        for(int i=0;i<s.length();i++){boolean seen=false;for(int j=0;j<i;j++)if(s.charAt(i)==s.charAt(j)){seen=true;break;}if(!seen)temp[n++]=s.charAt(i);}
        char[] out=new char[n];System.arraycopy(temp,0,out,0,n);return out;
    }
    public static void main(String[] args){Scanner sc=new Scanner(System.in);System.out.print("Text: ");String s=sc.nextLine();System.out.println(java.util.Arrays.toString(unique(s)));}
}
