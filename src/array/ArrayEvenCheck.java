package array;

public class ArrayEvenCheck {

	public static void main(String[] args) {
		// to print even and odd even numbers

		int [] arr= {1,2,3,4};
		for(int i=0;i<arr.length;i++) {
			if(arr[i] % 2==0) {
				System.out.println("Number " + arr[i] +  "is even.");
			}
			else {
				System.out.println("Number " + arr[i] +  "is odd.");
			}
		}
	}

}
