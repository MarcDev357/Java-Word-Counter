// Author: Marcus Wiggs

import java.util.Scanner;

public class WordCounter {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.println("Word Counter");
        System.out.print("Enter a string: ");

        String str = input.nextLine();

        System.out.println("You entered: " + str);

        int space = nextSpacePosition(str, 0);
        int nonSpace = nextNonSpacePosition(str, space);

        System.out.println("First space position: " + space);
        System.out.println("Next non-space position: " + nonSpace);

        input.close();
    }

    public static int nextSpacePosition(String str, int from) {

        for (int i = from; i < str.length(); i++) {
            
            if (str.charAt(i) == ' ') {
                return i;
            }
        }
        return str.length();
    }

    public static int nextNonSpacePosition(String str, int from) {

        for (int i = from; i < str.length(); i++) {
            
            if (str.charAt(i) != ' ') {
                return i;
            }
        }
        return str.length();
    }
}