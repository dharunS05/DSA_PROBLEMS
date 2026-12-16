package dsaprogram.sorting;

import java.util.Arrays;

public class InsertionSort {
	public void sort(int a[]) {
		for(int i=0;i<a.length;i++) {
			int key = a[i];
			int j = i-1;
			
			while(j>=0 && a[j]>key) {
				a[j+1] = a[j];
				j--;
			}
			a[j+1] = key;
		}
		System.out.println("Sorted Array:"+Arrays.toString(a));
	}
	
	public static void main(String[] args) {
		InsertionSort insertion = new InsertionSort();
		
		//Array to Sort
		int a[] = {6,5,3,4,2,1};
		
		//Array Before Sort
		System.out.println("Before Sorting: "+Arrays.toString(a));
		
		//after the sort
		insertion.sort(a);
	}
}
