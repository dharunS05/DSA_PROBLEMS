package dsaprogram;

public class Fibonnci {
	public static int fibonnci(int val) {
		if (val == 0) {
			return 0;
		}
		if(val == 1 || val == 2) {
			return 1;
		}
		
		return fibonnci(val-1)+fibonnci(val-2);
	}
	
	public static void main(String[] args) {
		System.out.println(fibonnci(7));
	}
}

// 0 1 1 2 3 5 8 13
// 0 1 2 3 4 5 6