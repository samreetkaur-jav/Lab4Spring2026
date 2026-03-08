import java.util.Random;

/**
 * Program that generates three random integers between 0 and 999.
 * The program prints the numbers and displays a bar chart using
 * stars where each star represents one hundred. A method is used
 * to print the stars.
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 2026
 */

public class BarChartMethods
{
    public static void main(String[] args)
    {
       
        int first, second, third;

        // create random number generator
        Random generator = new Random();

        // generate random numbers between 0 and 999
        first = generator.nextInt(1000);
        second = generator.nextInt(1000);
        third = generator.nextInt(1000);

       
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println();

        // bar chart header
        System.out.println("\nNUMBER BAR CHART");

        // print bar chart for each number
        System.out.print("Number 1: ");
        printStars(first);

        System.out.print("Number 2: ");
        printStars(second);

        System.out.print("Number 3: ");
        printStars(third);
    }

    /**
     * Method that prints stars based on hundreds value
     * @param input number used to determine number of stars
     */
    public static void printStars(int input)
    {
        // if number is less than 100
        if (input < 100) {
            System.out.println("<100 no stars");
        }
        else
        {
            // print one star for every 100
            for (int i = 0; i < input / 100; i++)
                System.out.print("*");

            // move to next line
            System.out.println();
        }
    }
}