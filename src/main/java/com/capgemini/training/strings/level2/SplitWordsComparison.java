package com.capgemini.training.strings.level2;
import java.util.*;
public class SplitWordsComparison {
    static String[] split(String s) {
        ArrayList<String> words = new ArrayList<>(); String word = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') { if (!word.isEmpty()) { words.add(word); word = ""; } }
            else word += c;
        }
        if (!word.isEmpty()) words.add(word);
        return words.toArray(new String[0]);
    }
    static boolean same(String[] a, String[] b) { return Arrays.equals(a, b); }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: "); String s = sc.nextLine().trim();
        String[] custom = split(s), builtIn = s.isEmpty() ? new String[0] : s.split("\\s+");
        System.out.println("Custom: " + Arrays.toString(custom));
        System.out.println("Built-in: " + Arrays.toString(builtIn));
        System.out.println("Match: " + same(custom, builtIn));
    }
}
