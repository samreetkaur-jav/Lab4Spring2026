import javax.swing.JOptionPane;

/**
 * Program that counts how many times a specific character
 * appears in a given string.
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 2026
 */

public class ProgChall5
{
    public static void main(String[] args)
    {
        // vars section
        String phrase, inputChar, output;
        char testChar;
        int count = 0;

        // input dialog for string
        phrase = JOptionPane.showInputDialog("Enter a String:");

        // input dialog for character
        inputChar = JOptionPane.showInputDialog("Enter the char to be assessed:");

        // trim and convert to char
        inputChar = inputChar.trim();
        testChar = inputChar.charAt(0);

        // for loop to count matches
        for (int i = 0; i <= phrase.length() - 1; i++)
        {
            if (phrase.charAt(i) == testChar)
                count++;
        }

        // output
        output = "In the phrase: " + phrase +
                 "\nThere are " + count + " " + testChar + "'s";

        JOptionPane.showMessageDialog(null, output);

        System.exit(0);
    }
}