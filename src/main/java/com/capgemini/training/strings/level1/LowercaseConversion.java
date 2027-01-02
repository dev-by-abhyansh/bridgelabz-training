package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class LowercaseConversion {
    static String convert(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            result += (c >= 'A' && c <= 'Z') ? (char)(c + 32) : c;
        }
        return result;
    }
    static boolean compare(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: "); String s = sc.nextLine();
        String custom = convert(s), builtIn = s.toLowerCase();
        System.out.println(custom);
        System.out.println("Match: " + compare(custom, builtIn));
    }
}
