
public class IfElseIf {

	public static void main(String[] args) {
		// to find the middle number among three numbers
		int x=20;
		int y=30;
		int z=50;
		if(x>y && x<z) {
			System.out.println("The number is middle:" +x);
		}
		else if(y>x && y<z) {
			System.out.println("The number is middle:" +y);
		}
		else {
			System.out.println("The number is middle:" +z);
		}

	}

}
