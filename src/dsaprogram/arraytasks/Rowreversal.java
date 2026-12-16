package dsaprogram.arraytasks;



public class Rowreversal {
	int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
	
	public void printArray() {
		for(int[] x:a) {
			for(int y:x) {
				System.out.print(y+" ");
			}
			System.out.println();
		}
	}
	public void rowReversalDisplay() {
		
		/*
		 *    1  2  3        3 2 1
		 *    4  5  6   -- > 6 5 4
		 *    7  8  9        9 8 7
		 * */
		
		for(int i=0;i<a.length;i++) {
			for(int j=a.length-1;j>=0;j--) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	public void colReversalDisplay() {
		/*
		 *    1  2  3        7 8 9  2,0  2,1  2,2
		 *    4  5  6   -- > 4 5 6  1,0  1,1  1,2
		 *    7  8  9        1 2 3	0,0  0,1  0,2
		 */
		
		for (int c = a.length-1; c>=0;c--) {
			for(int row = 0;row<a.length;row++) {
				System.out.print(a[c][row]+" ");
			}
			System.out.println();
		}
	}
	
	public void reverseRowInplaceArray() {
		for(int i= 0; i<a.length;i++) {
			int left=0,right=a.length-1;
			
			while(left<right) {
				int temp = a[i][left];
				a[i][left] = a[i][right];
				a[i][right] = temp;
				
				left++;
				right--;
			}
		}
		printArray();
		
	}
	
	public void reverseColumnArray() {
		for(int col = a.length-1;col>=0;col--) {
			int top=0,bottom = a.length-1;
			
			while(top<bottom) {
				int temp = a[top][col];
				a[top][col] = a[bottom][col];
				a[bottom][col] = temp;
				top++;
				bottom--;
			}
		}
		printArray();
	}
	
	public void transposeArray() {
		/*
		 *  1 2 3      1 4 7  0,0 1,0 2,0 
 		 *  4 5 6  - > 2 5 8  0,1 1,1 2,1
		 *  7 8 9      3 6 9  0,2 1,2 2,2
		 * */
		
		
		
		for(int i=0;i<a.length;i++) {
			for(int j=0; j<a.length; j++) {
				System.out.print(a[j][i]+" ");
			}
			System.out.println();
		}
	}
	
	public void tranposeInplaceArray() {
		int count = 0;
		for(int i=0;i<a.length;i++) {  // 0 | 1
			for(int j=i+1;j<a.length;j++) { // 1 | 2
				int temp = a[i][j]; //0,1 0,2
				a[i][j] = a[j][i]; // 0,1 - 1,0 0,2 2,0
				a[j][i] = temp; // 1,0 0,1 | 2,0 0,2
				
				count += 1;
			}
		}
		System.out.println("Total Iteration Count :"+count);
		printArray();
	}
	
	public void Rotation90Deg() {
		/*                                  Transpose     Row Rotation
		 *  1 2 3    7 4 1  | 2,0 1,0 0,0 | 1 4 7         7 4 1
		 *  4 5 6 -> 8 5 2  | 2,1 1,1 0,1 | 2 5 8 - - - > 8 5 2
		 *  7 8 9    9 6 3  | 2,2 1,2 0,2 | 3 6 9         9 6 3
		 * */
		
		for (int row = 0; row < a.length; row++) {
			for (int col = a.length-1; col >=0; col--) {
				System.out.print(a[col][row]+" ");
			}
			System.out.println();
			
		}
	}
	
	public void rotation90DegInplace() {
		/*                                  Transpose     Row Rotation
		 *  1 2 3    7 4 1  | 2,0 1,0 0,0 | 1 4 7         7 4 1
		 *  4 5 6 -> 8 5 2  | 2,1 1,1 0,1 | 2 5 8 - - - > 8 5 2
		 *  7 8 9    9 6 3  | 2,2 1,2 0,2 | 3 6 9         9 6 3
		 * */
		
		//transpose
		for(int i=0;i<a.length;i++) {
			for(int j=i;j<a.length;j++) {
				int t = a[i][j];
				a[i][j] = a[j][i];
				a[j][i] = t;
			}
		}
		
		// right rotation
		for(int i=0;i<a.length;i++) {
			int left = 0, right = a.length-1;
			while(left<right) {
				int t = a[i][left];
				a[i][left] = a[i][right];
				a[i][right] = t;
				right--;
				left++;
			}
		}
		printArray();
	}
	
	public void reverse90DegAntiClock() {
		/*                                  Transpose     column Rotation
		 *  1 2 3    3 6 9  | 0,2 1,2 2,2 | 1 4 7         3 6 9
		 *  4 5 6 -> 2 5 8  | 0,1 1,1 2,1 | 2 5 8 - - - > 2 5 8
		 *  7 8 9    1 4 7  | 0,2 1,2 2,2 | 3 6 9         1 4 7
		 * */
		
		System.out.println("============ Tranpose of Array ===========");
		tranposeInplaceArray();
		System.out.println("===========  Column Rotation  ============");
		reverseColumnArray();
		System.out.println("======== The Anti Clock Wise Array=========");
		printArray();
	}
	public static void main(String[] args) {
		
		//row reverssal without affecting original array
		Rowreversal obj = new Rowreversal();
		
//		obj.rowReversalDisplay();
		
		//col reversal without affecting original array
//		obj.colReversalDisplay();
		
		
		// now reverse that affect original Array
//		System.out.println("Before Reverse");
//		obj.printArray();
//		
//		System.out.println("After the Reverse");
//		obj.reverseRowInplaceArray();

//		// reverse col inplace of original array
//		System.out.println("Before Reverse");
//		obj.printArray();
//		
//		System.out.println("After the Reverse");
//		obj.reverseColumnArray();
		
		//tranpose of array
//		System.out.println("Original Array");
//		obj.printArray();
//		System.out.println("Transpose of Array");
//		obj.transposeArray();
		
		//transpose of array inplace of Tranpose
//		System.out.println("Original Array");
//		obj.printArray();
//		System.out.println("Transpose of Array");
//		obj.tranposeInplaceArray();
		
		// Rotation of Array 90Degree clockWise
//		System.out.println("Original Array");
//		obj.printArray();
//		System.out.println("90 Degree Rotation of Array");
//		obj.Rotation90Deg();
		
		//rotation of Array 90 Degree Clock Wise
//		System.out.println("Original Array");
//		obj.printArray();
//		System.out.println("90 Degree Rotation of Array");
//		obj.rotation90DegInplace();
//		
//		
		
		//anti 90 deg rotation of array
		System.out.println("Original Array");
		obj.printArray();
		System.out.println("90 Degree Rotation of Array");
		obj.reverse90DegAntiClock();
		
		
	}
}
