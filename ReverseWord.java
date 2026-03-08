import java.util.Scanner;

/**
 * Program that checks if a word has the property that
 * when the first letter is moved to the end and the result
 * is reversed, the original word is obtained.
 * Processing stops when the word quit is reached.
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 2026
 */

public class ReverseWord {
      
    public static void main(String[] args) {
        
        // variable declarations
        String original, partial, flippedWord, reverseWord, again;
        char firstChar;

        
        Scanner keyboard = new Scanner(System.in);

        do {
            System.out.print("Enter words separated by a space ending with the word quit: ");

            // read first word
            original = keyboard.next().toLowerCase();

            // process words until quit
            while (!original.equals("quit"))
            {
                // get first character
                firstChar = original.charAt(0);

                // get rest of word
                partial = original.substring(1);

                // move first character to the end
                flippedWord = partial + firstChar;

                // reverse the word
                reverseWord = "";

                for (int i = flippedWord.length() - 1; i >= 0; i--)
                {
                    reverseWord += flippedWord.charAt(i);
                }

                // check if reversed word equals original
                if (original.equals(reverseWord)){
                    System.out.println(original + " works"); }
                else
                    System.out.println(original + " does not work");

                // get next word
                original = keyboard.next().toLowerCase();
            }

            System.out.print("Enter yes to process another line? ");
            again = keyboard.next();

        } while (again.equalsIgnoreCase("yes"));
    }
}