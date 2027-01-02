package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class StringComparison {
    static boolean compare(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two words: ");
        String a = sc.next(), b = sc.next();
        System.out.println("User-defined: " + compare(a, b));
        System.out.println("equals(): " + a.equals(b));
    }
}
