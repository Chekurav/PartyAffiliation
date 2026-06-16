import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {

        // Declare variables for party choice and trash
        Scanner in = new Scanner(System.in);
        String choice = "";
        String trash = "";

        // Display menu and prompt user for their party affiliation
        System.out.println("Enter your party affiliation:");
        System.out.println("D - Democrat");
        System.out.println("R - Republican");
        System.out.println("I - Independent");
        System.out.print("Enter your choice: ");

        // Read in the choice as a String
        choice = in.nextLine();

        // If the user chose D, output Democratic Donkey
        if (choice.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        }
        // If the user chose R, output Republican Elephant
        else if (choice.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        }
        // If the user chose I, output Independent Person
        else if (choice.equals("I")) {
            System.out.println("You get an Independent Person.");
        }
        // Otherwise output Other
        else {
            System.out.println("You get an Other.");
        }

    }
}