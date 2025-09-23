package array;

public class SumOfArray {

	public static void main(String[] args) {
		//to sum of the array
		int [] arr= {1,2,3,4};
		int sum=0,average = 0;
		for (int num:arr ) {
			sum=sum+num;
			average= sum /arr.length;
		}
		System.out.println(sum);
		System.out.println(average);

	}

}
