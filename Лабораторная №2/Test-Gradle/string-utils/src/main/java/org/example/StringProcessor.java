package org.example;

import org.apache.commons.lang3.StringUtils;

public class StringProcessor {

    public static String process(String input) {
        if (input == null) return "";

        String capitalized = StringUtils.capitalize(input);
        return StringUtils.reverse(capitalized);
    }
}