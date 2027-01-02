package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class TrimSpaces {
    static String trim(String s) {
        int start=0,end=s.length()-1;
        while(start<s.length()&&s.charAt(start)==' ') start++;
        while(end>=start&&s.charAt(end)==' ') end--;
        String result="";
        for(int i=start;i<=end;i++) result+=s.charAt(i);
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); System.out.print("Text: "); String s=sc.nextLine();
        String custom=trim(s);
        System.out.println("Custom: ["+custom+"]");
        System.out.println("Built-in: ["+s.trim()+"]");
        System.out.println("Match: "+custom.equals(s.trim()));
    }
}
