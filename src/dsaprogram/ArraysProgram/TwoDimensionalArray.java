package dsaprogram.ArraysProgram;

public class TwoDimensionalArray {
	// global array
	int [][] a;
	int MIN = Integer.MIN_VALUE;
	
	//constructor for initialize 2d array
	public TwoDimensionalArray(int row,int col) {
		
		a = new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				a[i][j] = MIN;
			}
		}
	}
	
	//Add value
	public void addValue(int r,int c,int v) {
		if(a[r][c]==MIN) {
			a[r][c] = v;
			System.out.println("The Value is Added.../");
		}
		else {
			System.out.println("The Values are Already Present");
		}
	}
	
	//traversal
	public void traversal() {
		for(int r = 0 ; r<a.length;r++) {
			for(int c=0;c<a[r].length;c++) {
				System.out.print(a[r][c]+" ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		TwoDimensionalArray arr = new TwoDimensionalArray(3, 2);
//		System.out.println(arr.a.length);
		arr.traversal();
		
		arr.addValue(0, 0, 10);
		arr.addValue(1,1, 30);
		arr.traversal();
	}
}
