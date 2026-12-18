package com.String;

public class String_Basics {
    static void main() {
        // Same value same objects --> Str pool
        String name = "Sujoy";
        String name2 = "Sujoy";

        System.out.println(name == name2); // (true) compares value and memory location

        // Same value different objects
        String a = new String("mondal");
        String b = new String("mondal");

        System.out.println(a == b); // (false) value same but memory location different

        System.out.println(a.equals(b)); // (true) only compares value

    }
}
