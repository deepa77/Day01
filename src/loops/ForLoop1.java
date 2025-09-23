package loops;

public class ForLoop1 {

	public static void main(String[] args) {
		// print even numbers from 2 to n
		int n = 5;
		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0) {
				System.out.print(i+ " ");
			}

		}

	}
}
