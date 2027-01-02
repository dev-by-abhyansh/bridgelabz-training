package com.capgemini.training.strings.level2;
import java.util.Scanner;
public class StringLengthWithoutLength {
    static int findLength(String s) {
        int count = 0;
        while (true) { try { s.charAt(count); count++; } catch (StringIndexOutOfBoundsException e) { break; } }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: "); String s = sc.next();
        System.out.println("Custom length: " + findLength(s));
        System.out.println("Built-in length: " + s.length());
    }
}
