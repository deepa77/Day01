import java.util.Scanner;

public class GradingSystem {

	public static void main(String[] args) {

		try (Scanner total = new Scanner(System.in)) {
			System.out.println("Enter the marks of student:");
			int marks = total.nextInt();

			if (marks >= 90) {
				System.out.println("Grade: A+");
			} else if (marks >= 80 && marks < 90) {
				System.out.println("Grade: A");
			} else if (marks >= 70 && marks < 80) {
				System.out.println("Grade: B+");
			} else if (marks >= 60 && marks < 70) {
				System.out.println("Grade: B");
			} else if (marks >= 50 && marks < 60) {
				System.out.println("Grade: C+");
			} else if (marks >= 40 && marks < 50) {
				System.out.println("Grade: C");
			} else if (marks >= 30 && marks < 40) {
				System.out.println("Grade: D");
			} else {
				System.out.println("NG");
			}
		}

	}

}
