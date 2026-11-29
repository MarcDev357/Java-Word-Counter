// Author: Marcus Wiggs

import java.util.Scanner;

public class WordCounter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Word Counter");
        System.out.print("Enter a string: ");

        String str = input.nextLine();

        int wordCount = countWords(str);

        System.out.println("Word count: " + wordCount);

        input.close();
    }

    /**
     * Finds the position of the next blank character in a String.
     * If none exists, the length of the string is returned.
     * @param str string containing characters to search
     * @param from character position where the search starts
     * @return character position of the next blank character
     */
    public static int nextSpacePosition(String str, int from) {

        for (int i = from; i < str.length(); i++) {

            if (str.charAt(i) == ' ') {
                return i;
            }
        }

        return str.length();
    }

    /**
     * Finds the position of the next non-blank character in a String.
     * If none exists, the length of the string is returned.
     * @param str string containing characters to search
     * @param from character position where the search starts
     * @return character position of the next non-blank character
     */
    public static int nextNonSpacePosition(String str, int from) {

        for (int i = from; i < str.length(); i++) {

            if (str.charAt(i) != ' ') {
                return i;
            }
        }

        return str.length();
    }

    /**
     * Count the number of words in a given string.
     * A word is a sequence of characters separated by any number of spaces.
     * @param str string to count words in
     * @return number of words in str
     */
    public static int countWords(String str) {

        int count = 0;
        int position = nextNonSpacePosition(str, 0);

        while (position < str.length()) {

            count++;

            position = nextSpacePosition(str, position);

            position = nextNonSpacePosition(str, position);
        }

        return count;
    }
}
