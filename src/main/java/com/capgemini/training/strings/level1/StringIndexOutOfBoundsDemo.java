package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class StringIndexOutOfBoundsDemo {
    static void generate(String s) { System.out.println(s.charAt(s.length())); }
    static void handle(String s) {
        try { System.out.println(s.charAt(s.length())); }
        catch (StringIndexOutOfBoundsException e) { System.out.println("Handled: " + e); }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: "); String s = sc.nextLine();
        try { generate(s); } catch (StringIndexOutOfBoundsException e) { System.out.println("Generated: " + e); }
        handle(s);
    }
}
