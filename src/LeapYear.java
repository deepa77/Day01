import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		try (
				Scanner a = new Scanner(System.in)) {
			System.out.println("enter a year:");
			int year = a.nextInt();
			if (year % 400 == 0 && year % 4 == 0 || year % 100 != 0) {
				System.out.println("The year is leap year:" + year);
			} else {
				System.out.println("The year is not leap year:" + year);
			}
		}

	}

}
