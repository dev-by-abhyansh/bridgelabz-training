package com.capgemini.training.strings.level1;
import java.util.Scanner;
public class ArrayIndexOutOfBoundsDemo {
    static void generate(String[] names) { System.out.println(names[names.length]); }
    static void handle(String[] names) {
        try { System.out.println(names[names.length]); }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("Handled: " + e); }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[3];
        for (int i = 0; i < names.length; i++) { System.out.print("Name: "); names[i] = sc.nextLine(); }
        try { generate(names); } catch (ArrayIndexOutOfBoundsException e) { System.out.println("Generated: " + e); }
        handle(names);
    }
}
