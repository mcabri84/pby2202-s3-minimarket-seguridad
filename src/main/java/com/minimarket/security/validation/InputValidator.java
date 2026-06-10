package com.minimarket.security.validation;

public class InputValidator {

    public static boolean hasDangerousContent(String value) {
        if (value == null) {
            return false;
        }

        String text = value.toLowerCase();

        return text.contains("<script")
                || text.contains("</script")
                || text.contains("javascript:")
                || text.contains("onerror")
                || text.contains("onload")
                || text.contains("<iframe")
                || text.contains("<img")
                || text.contains("<svg")
                || text.contains("drop table")
                || text.contains("' or '1'='1")
                || text.contains("\" or \"1\"=\"1");
    }
}
