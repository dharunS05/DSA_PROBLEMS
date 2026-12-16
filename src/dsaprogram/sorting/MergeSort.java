package dsaprogram.sorting;

import java.util.Arrays;

public class MergeSort {
	public static void merge(int[] a,int li,int mid,int hi) {
		int[] temp = new int[hi-li+1]; // Temporary Array
		int left = li, right = mid+1 ; //  Left and Right Array Starting Pointer
		int idx = 0;
		
		while(left<=mid && right<=hi) {
			if(a[left]<a[right]) {
				temp[idx] = a[left++];
			}
			else {
				temp[idx] = a[right++];
			}
			
			idx++;
		}
		
		while(left<=mid) {
			temp[idx++] = a[left++];
		}
		
		while(right <= hi) {
			temp[idx++] = a[right++];
		}
		
		for(int i= 0;i<temp.length;i++) {
			a[li+i] = temp[i];
		}
	}
	
	public static void divide(int[] a,int li,int hi) {
		if(li<hi) {
			int mid = (li+hi)/2;
			
			divide(a,li,mid);
			divide(a,mid+1,hi);
			merge(a,li,mid,hi);
		}
	}
	
	public static void main(String[] args) {
		int[] a = {7,4,5,3,2,9,1,6,8};
		
		System.out.println("Before the Sorting: "+Arrays.toString(a));
		divide(a,0,a.length-1);
		System.out.println("After the Sorting: "+Arrays.toString(a));
	}
}
