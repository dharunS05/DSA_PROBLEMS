package dsaprogram;

public class Sumation {
	public static int sum(int no) {
		if(no==0) {
			return 0;
		}
		
		return no+sum(no-1);
	}
	
	public static void main(String[] args) {
		System.out.println(sum(5));  // 5 4 3 2 1
	}
}
