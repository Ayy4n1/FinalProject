package org.example.util;

public class Util {

    public static String toTitleCase(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() > 0) {
                String titleWord = word.substring(0, 1).toUpperCase()
                        + word.substring(1).toLowerCase();
                result += titleWord;
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}