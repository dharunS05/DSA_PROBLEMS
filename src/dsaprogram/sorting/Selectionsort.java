package dsaprogram.sorting;

import java.util.Arrays;

public class Selectionsort {
	public static void selectionSort() {
		int[] arr = {5,4,2,1,6,7,3,0};
		for(int j=0;j<arr.length;j++) { // 0 1
		int min = j; // 0 1
		for(int i=j+1;i<arr.length;i++) { //1 2
			if(arr[i] < arr[min]) { //0  2 1
				min = i;
			}
		}
		
		
		int t = arr[j];
		arr[j] = arr[min];
		arr[min] = t;
		}
		System.out.println(Arrays.toString(arr));
	}
	
	
	//quick sort

	public static void main(String[] args) {
		selectionSort();
	}
}
