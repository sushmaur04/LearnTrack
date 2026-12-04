package com.airtribe.learntrack.util;

public class InputValidator {
    public static boolean isPositiveInteger(String input) {
        if (input == null) {
            return false;
        }
        try {
            return Integer.parseInt(input.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isNotBlank(String input) {
        return input != null && !input.trim().isEmpty();
    }
}
