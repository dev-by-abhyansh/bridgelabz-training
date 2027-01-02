package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class StringToCharacterArray {
    static char[] convert(String s) {
        char[] a = new char[s.length()];
        for (int i = 0; i < s.length(); i++) a[i] = s.charAt(i);
        return a;
    }
    static boolean compare(char[] a, char[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) if (a[i] != b[i]) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: "); String s = sc.next();
        System.out.println("Arrays match: " + compare(convert(s), s.toCharArray()));
    }
}
