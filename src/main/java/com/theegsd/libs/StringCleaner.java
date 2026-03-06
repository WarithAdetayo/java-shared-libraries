package com.theegsd.libs;

public class StringCleaner {

    private StringCleaner(){}

    public static String normaliseSpaces(String input) {
        if (input == null) {
            return null;
        }
        return input.trim().replaceAll("\\s+", " ");
    }
}
