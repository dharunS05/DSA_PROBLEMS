package dsaprogram;

public class Recursion2 {
	public static void print(int no) {
		if(no == 0) {
			return;
		}
		
		System.out.println(no);
		print(no-1);
	}
	public static void main(String[] args) {
		print(10);
	}
}
