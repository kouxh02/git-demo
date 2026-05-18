package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println(welcomeMessage("Git"));
    }

    public static String welcomeMessage(String name) {
        return "Welcome again, " + name + "!";
    }
}
