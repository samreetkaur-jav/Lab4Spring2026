import java.util.Scanner;

/**
 * Program that prints a diamond star pattern based on a user
 * provided maximum width. If the width entered is even,
 * the program adds 1 to make it odd so the diamond prints correctly.
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 2026
 */

public class Stars {
    
    public static void main(String[] args)  {
        
    
        int width, line, spaces, stars;
        
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();

        // ensure width is odd
        if (width % 2 == 0){
           width++;}

        // top half of diamond
        for (line = 1, spaces = width / 2; line <= width / 2 + 1; line++, spaces--)
        {
            // print spaces
            for (int i = 1; i <= spaces; i++)
            {
                System.out.print(" ");
            }

            // print stars
            for (stars = 1; stars <= line * 2 - 1; stars++)
            {
                System.out.print("*");
            }

            System.out.println();
        }

        // bottom half of diamond
        for (line = width / 2; line > 0; line--)
        {
            spaces = width / 2 - line + 1;

            // print spaces
            for (int i = 1; i <= spaces; i++)
            {
                System.out.print(" ");
            }

            // print stars
            for (stars = 1; stars <= line * 2 - 1; stars++)
            {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}