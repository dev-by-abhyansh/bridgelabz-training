package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class NumberFormatExceptionDemo {
    static void generate(String s) { System.out.println(Integer.parseInt(s)); }
    static void handle(String s) {
        try { System.out.println(Integer.parseInt(s)); }
        catch (NumberFormatException e) { System.out.println("Handled: " + e); }
        catch (RuntimeException e) { System.out.println("Runtime exception: " + e); }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: "); String s = sc.nextLine();
        try { generate(s); } catch (NumberFormatException e) { System.out.println("Generated: " + e); }
        handle(s);
    }
}
