package com.example;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Translator {
    private final HashMap<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        if (english == null || english.isBlank()
                || ukrainian == null || ukrainian.isBlank()) {
            throw new IllegalArgumentException("Слова не можуть бути порожніми");
        }

        dictionary.put(english.trim().toLowerCase(), ukrainian.trim());
    }

    public String translate(String phrase) {
        if (phrase == null || phrase.isBlank()) {
            return "";
        }

        Pattern pattern = Pattern.compile("[\\p{L}]+|[^\\p{L}]+");
        Matcher matcher = pattern.matcher(phrase);
        StringBuilder result = new StringBuilder();

        while (matcher.find()) {
            String part = matcher.group();

            if (part.matches("[\\p{L}]+")) {
                String translated = dictionary.get(part.toLowerCase());

                if (translated == null) {
                    result.append(part);
                } else if (Character.isUpperCase(part.charAt(0))) {
                    result.append(capitalize(translated));
                } else {
                    result.append(translated);
                }
            } else {
                result.append(part);
            }
        }

        return result.toString();
    }

    private String capitalize(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1);
    }

    public Map<String, String> getDictionary() {
        return new HashMap<>(dictionary);
    }
}

