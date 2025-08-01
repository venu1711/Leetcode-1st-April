package com.venu;

public class HashImpl {
    public static void main(String[] args) {
        String name = "Venu";
        String name2 = "Venu";
        int code = name.hashCode();
        int code2 = name2.hashCode();
        System.out.println(code);
        System.out.print(code2);
    }
}