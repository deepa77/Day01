package array;
// This is the array program in java to input elements in different way
public class ArrayDemo {

	public static void main(String[] args) {
		//method 1
		int [] arr1 =new int[4];
		arr1[0]=10;
		arr1[1]=20;
		arr1[2]=30;
		arr1[3]=40;
		//method 2
		int [] arr2= {10,20,30,40};
		
		//print all elements of array using  for loop
		for(int i=0;i<=3;i++) {
			System.out.println(arr1[i]);
		}
		//print all elements of array using  for each loop
				for(int num:arr1) {
					System.out.println(num);
				}
	
		// method 1 to print the length of an array using for loop
		for( int i=0;i<=arr1.length-1;i++) {
			System.out.println(arr1[i]);
		}
		// method 2 to print the length of array using for loop
		for( int i=0;i<arr1.length;i++) {
			System.out.println(arr1[i]);
		}
		//print double of all elements of arr2 using for each loop
		for(int num:arr2) {
			System.out.println(num*2);
		}

	}

}
