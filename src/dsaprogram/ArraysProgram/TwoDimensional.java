package dsaprogram.ArraysProgram;

public class TwoDimensional {
	public static void main(String[] args) {
		
	
	int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
	int  sum  = 0;
	//sum of all values:
	for(int[] row:a) {
		for(int col:row) {
//			System.out.println(col);
			sum += col;
		}
	}
	
	System.out.println("Sum of All Values: "+sum);
	
	// Sum of Intersect
	int sum1 = 0;
	
	for(int i=0;i<a.length;i++) {
		sum1 += a[i][i];
	}
	System.out.println("Sum of Intersect: "+ sum1);
	
	// Sum of anti-Intersect
		int sum2 = 0;
		int k = 0;
		for(int[] row:a) {
			sum2 += row[a.length-1-k];
			k++;// 3-1 2-0
		}
		System.out.println("Sum of Intersect: "+ sum2);
		
		// Sum of Rows
		
		
		for(int i=0;i<a.length;i++) {
			int sum3 = 0;
			for(int j=0;j<a.length;j++) {
				sum3 += a[i][j];
				
			}
			System.out.println("Row "+i+"Sum of Values is "+sum3);
		}
		
		for(int i=0;i<a.length;i++) {
			int sum3 = 0;
			for(int j=0;j<a.length;j++) {
				sum3 += a[j][i];
				
			}
			System.out.println("Column "+i+"Sum of Values is "+sum3);
		}
		
		// print only Even Index 
		sum = 0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				if(i%2==0 &&j%2==0) {
					sum += a[i][j];
				}
				
			}
		}
			System.out.println("Sum of Values is "+sum);
			
			// print only ODD Index 
			sum = 0;
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<a.length;j++) {
					if(i%2!=0 && j%2!=0) {
						sum += a[i][j];
					}
					
				}}
				System.out.println("Sum of Values is "+sum);
		
			}	
}
