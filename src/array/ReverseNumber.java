package array;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 1234;
		int rev = 0, r;
		for (int i = num; i >= 0; i = i / 10) {
			r = i % 10;
			rev = (rev * 10) + r;
		}

		System.out.println("reverse number is:"  +rev);

	}

}
