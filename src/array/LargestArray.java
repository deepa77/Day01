package array;

public class LargestArray {

	public static void main(String[] args) {
		//to find the largest array
		int [] numbers = { 10,2,30,40,5,89};
		int largest =numbers[0];
		
		for(int i=1;i<numbers.length; i++) {
			if(largest<numbers[i]) {
				largest=numbers[i];
			}
			
		}
		System.out.println("Largest numbers is: " +largest);
		
	}

}
