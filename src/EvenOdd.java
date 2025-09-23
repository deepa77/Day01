import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {

		try (Scanner a = new Scanner(System.in)) {
			System.out.println("enter the number from the input");

			int num = a.nextInt();

			if (num % 2 == 0) {
				System.out.println("The number is even:" + num);
			} else {
				System.out.println("The number is odd:" + num);
			}
		}

	}
}