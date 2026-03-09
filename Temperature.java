import java.util.Scanner;

/**
 * Temperature conversion program.
 * The program asks the user to enter a number and a unit (C or F).
 * If F is entered it converts Fahrenheit to Celsius.
 * If C is entered it converts Celsius to Fahrenheit.
 * If another letter is entered the user stays in a while pit until
 * a valid unit is provided. The program repeats if the user enters yes.
 *
 * @author Samreet Kaur
 * @version v2.0
 * @since 2026
 */

public class Temperature
{
    public static void main(String[] args) {
        
         //variables
        double inputTemp, outputTemp;
        char inputUnit;
        String again;

    
        Scanner keyboard = new Scanner(System.in);

        do {
            
            
            System.out.print("Enter a whole number, a space, and C or F (ie 100 F converts to Cels): ");
            String input = keyboard.next().toUpperCase();

            inputUnit = input.charAt(input.length() - 1);
            inputTemp = Double.parseDouble(input.substring(0, input.length() - 1));

            //while loop for validating unit input
            while (!(inputUnit == 'C' || inputUnit == 'F'))
            {
                System.out.print("Invalid unit. Enter C or F: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }

            // Operations + Output
            if (inputUnit == 'F')
            {
                outputTemp = (inputTemp - 32) * 5.0 / 9;
                System.out.printf("%.0fF converted is: %.1fC\n", inputTemp, outputTemp);
            }
            else
            {
                outputTemp = inputTemp * 9.0 / 5 + 32;
                System.out.printf("%.0fC converted is: %.1fF\n", inputTemp, outputTemp);
            }

            // Ask user if they want another conversion
            System.out.print("Enter yes to calculate another temperature: ");
            again = keyboard.next();

        } while (again.equalsIgnoreCase("yes"));
    }

}