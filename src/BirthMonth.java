import java.util.Scanner; // imports a scanner

public class BirthMonth
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in); //names the scanner
        System.out.println("What is your birth month [1-12]? "); // collects input from the user
        if (in.hasNextInt()) // if it's an integer value
        {
            int birthMonth = in.nextInt(); // this assigns it to an integer value
            in.nextLine(); // this clears the buffer
            if (birthMonth == (1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12)) // (i didn't know how to write this any smaller, if you could remind me how to, that would  be great)
            {
                System.out.println("You said your birth month is " + birthMonth + "."); // successful completion
            }
            else // if it's not a number between 1 and 12 inclusive
            {
                System.out.println("You entered an incorrect month value (" + birthMonth + ").");
            }
        }
        else if (in.hasNextDouble()) // if the user enters sa double value
        {
            double doubleTrash = in.nextDouble(); // assigns the double value to variable "doubleTrash"
            in.nextLine(); // clears the buffer
            System.out.println("You entered an incorrect value (" + doubleTrash + "). Decimals are not allowed.");
        }
        else // if it's letters
        {
            String trash = ""; // makes the trash a string value
            in.nextLine(); // this clears the buffer
            System.out.println("You entered an incorrect month value (" + trash + ").");
        }
    }
}