package loops;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// to check whether a given number is prime or not
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter any number: ");
		int num = scanner.nextInt();
		boolean isPrime = true;
		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0) {
				isPrime = false;
				break;
			}
		}

		if (isPrime)

		{
			System.out.println("number is prime:" + num);
			
		} 
		else {
			System.out.println("number is  not a prime:" + num);

		}
		scanner.close();
	}
}
