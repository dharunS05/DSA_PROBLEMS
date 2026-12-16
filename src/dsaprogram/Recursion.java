package dsaprogram;

public class Recursion {
	static void print(int no) {
		if(no == 0) {
			return;
		}
		
		print(no-1);
		System.out.println(no);
	}
	
	public static void main(String[] args) {
		print(10);
	}
}
