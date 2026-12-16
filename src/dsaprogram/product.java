package dsaprogram;

public class product {
	public static int product(int no) {
		if(no == 0) {
			return 1;
		}
		
		return no*product(no-1);
	}
	
	public static void main(String[] args) {
		System.out.println(product(5));
	}
}
