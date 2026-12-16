package dsaprogram.search;

public class BinarySearch {

		public void search(int a[],int v) {
			int li = 0, hi= a.length-1;
			
			while(li<=hi) {
				int mid = (li+hi)/2;
				
				if(a[mid] == v) {
					System.out.println("Value Found at Index :"+mid);
					return;
				}
				
				else if(a[mid] < v) {
					li = mid+1;
				}
				else {
					hi = mid-1;
				}
			}
			System.out.println("Value Not Found");
		}
		
		public static void main(String[] args) {
			BinarySearch bs = new BinarySearch();
			
			int a[] = {1,2,3,4,5,6,7,8,9};
			
			bs.search(a, 0);
		}
}
