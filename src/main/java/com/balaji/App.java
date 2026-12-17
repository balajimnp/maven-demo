package com.balaji;

public class App {

    private static String password = "$$$$$jgkkjhkj";

    public static void main(String[] args) {
        System.out.println(greet("World"));
    }

    public static String greet(String name) {
        return "Hello, " + name + "!";
    }
}
