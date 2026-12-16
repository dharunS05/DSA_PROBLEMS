package dsaprogram.sorting;

import java.util.Arrays;

public class Quicksort {
	
	public int getPivot(int[] a,int li,int hi) {
		int pivot = hi;
		int j = li-1;
		for(int i = li;i<=hi;i++) {
			if(a[i] <= a[pivot]) {
				j++;
				int t = a[j];
				a[j] = a[i];
				a[i] = t;
			}
		}
		
		return j;
		
	}
	
	public void divide(int a[],int li,int hi) {
		if(li<hi) {
			int pivot = getPivot(a,li,hi);
			
			divide(a,li,pivot-1); // left side
			divide(a,pivot+1,hi);
		}
	}
	
	public static void main(String[] args) {
			Quicksort q = new Quicksort();
			
			//Array 
			int[] arr = {5,4,2,1,6,7,3,0};
			
			//Array Before the Sorting
			System.out.println("The Original Array: "+Arrays.toString(arr));
			
			//calling quicksort
			q.divide(arr, 0, arr.length-1);
	
			//Array After the Sorting
			System.out.println("The Sorted Array: "+Arrays.toString(arr));
			
	}
}	
