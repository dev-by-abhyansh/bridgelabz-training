package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class IllegalArgumentExceptionDemo {
    static void generate(String s) { System.out.println(s.substring(3, 1)); }
    static void handle(String s) {
        try { System.out.println(s.substring(3, 1)); }
        catch (IllegalArgumentException e) { System.out.println("Handled: " + e); }
        catch (RuntimeException e) { System.out.println("Runtime exception: " + e); }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text (at least 3 characters): "); String s = sc.nextLine();
        try { generate(s); } catch (IllegalArgumentException e) { System.out.println("Generated: " + e); }
        handle(s);
    }
}
