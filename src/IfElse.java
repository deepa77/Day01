import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
		try (
				Scanner first = new Scanner(System.in)) {
			System.out.println("enter first number:");
			int a = first.nextInt();
			try (Scanner second = new Scanner(System.in)) {
				System.out.println("enter second number:");
				int b = second.nextInt();
				if (a > b) {
					System.out.println("the number is largest:" + a);

				} else {
					System.out.println("the number is largest:" + b);
				}
			}
		}

	}

}
