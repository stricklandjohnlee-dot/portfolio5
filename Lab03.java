/*
 * John Lee Strickland
 */
import java.util.Scanner;
public class Lab03 {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
        double[] temperatures = new double[10]; //Creates the array for the temperatures
        double sum = 0;

        System.out.println("Welcome to temperatures below average.");
        System.out.println("Please enter each temperature for each day below!");

        // Inputs
        for (int i = 0; i < 10; i++) //Asks for a temperature input until 10 times
        {
            System.out.print("Day " + (i + 1) + "\n"); 
            temperatures[i] = keyboard.nextDouble();
            sum += temperatures[i]; //Adds up all of the temperatures
        }

        // Average
        double average = sum / 10; //Takes the sum added earlier and divides it by 10 to find the average.
        System.out.printf("\nThe average temperature was %.1f\n\n", average); 

        // Which days are below average
        System.out.println("Below Average Days and Temperatures:\n"); 

        for (int i = 0; i < 10; i++) //Looks back over the temperatures
        {
            if (temperatures[i] < average) //Picks out which ones were below the calculated average
            {
                System.out.printf("Day %d: %.1f\n", (i + 1), temperatures[i]); //Puts out the days that were below average
            }
        }

        System.exit(0);
    }
}
		
		
	


