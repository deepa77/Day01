package loops;

public class Factorial {

	public static void main(String[] args) {
		//find the factorial numbers of 5
		
				int factorial = 1;
				for (int i = 1; i <= 5; i++) {
		            factorial *= i; // Multiply factorial by the current number
		        }
				System.out.println("Factorial of is " + factorial);

	}

}
