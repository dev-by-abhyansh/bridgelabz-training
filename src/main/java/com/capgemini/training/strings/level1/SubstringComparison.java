package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class SubstringComparison {
    static String makeSubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) result += s.charAt(i);
        return result;
    }
    static boolean compare(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Text: "); String s = sc.next();
        System.out.print("Start and end index: "); int start = sc.nextInt(), end = sc.nextInt();
        if (start < 0 || end < start || end > s.length()) { System.out.println("Invalid indexes"); return; }
        String custom = makeSubstring(s, start, end), builtIn = s.substring(start, end);
        System.out.println(custom + " | " + builtIn);
        System.out.println("Match: " + compare(custom, builtIn));
    }
}
