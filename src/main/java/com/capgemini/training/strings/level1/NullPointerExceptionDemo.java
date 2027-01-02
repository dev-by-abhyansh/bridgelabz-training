package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class NullPointerExceptionDemo {
    static void generate() {
        String text = null;
        System.out.println(text.length());
    }
    static void handle() {
        String text = null;
        try { System.out.println(text.length()); }
        catch (NullPointerException e) { System.out.println("Handled: " + e); }
    }
    public static void main(String[] args) {
        try { generate(); } catch (NullPointerException e) { System.out.println("Generated: " + e); }
        handle();
    }
}
