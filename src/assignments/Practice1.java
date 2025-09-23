package assignments;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		// take the input from the user
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the adjective1:");
		String adjective1 = scanner.nextLine();
		System.out.println("Enter the adjective2:");
		String adjective2 = scanner.nextLine();
		System.out.println("Enter the name of bird:");
		String typeOfBird = scanner.nextLine();
		System.out.println("Enter the room of the house:");
		String roomOfHouse = scanner.nextLine();
		System.out.println("Enter the verb1:");
		String verb1 = scanner.nextLine();
		System.out.println("Enter the verb2:");
		String verb2 = scanner.nextLine();
		System.out.println("Enter the name of relative:");
		String relativeName = scanner.nextLine();
		System.out.println("Enter the noun:");
		String noun = scanner.nextLine();
		System.out.println("Enter the liquid name:");
		String aLiquid = scanner.nextLine();
		System.out.println("Enter the verb3:");
		String verb3 = scanner.nextLine();
		System.out.println("Enter the plural:");
		String plural = scanner.nextLine();
		System.out.println("Enter the plural noun:");
		String pluralNoun = scanner.nextLine();
		System.out.println("Enter the verb4:");
		String verb4 = scanner.nextLine();
		System.out.println("Enter the noun2:");
		String noun2 = scanner.nextLine();
		System.out.print("It was a " + adjective1 + ",cold November day.");
		System.out.println("I woke up to the " + adjective2 + "smell of " + typeOfBird + "roasting in the "
				+ roomOfHouse + "downstairs.");
		System.out.println("I" + verb1 + "down the stairs to see if I could help" + verb2 + "the dinner.");
		System.out.println("My mom said, See if " + relativeName + "needs a fresh " + noun + ".");
		System.out.println("So I carried a tray of glasses full of " + aLiquid + "into the " + verb3 + "room.");
		System.out.println("When I got there, I couldn't believe my" + plural + "!");
		System.out.println("There were " + pluralNoun + " " + verb4 + " " + "on the " + noun2 + "!");

		scanner.close();
	}

}
