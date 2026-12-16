package dsaprogram;

public class LongestPalindrome {
	public static boolean isPalindrome(String s) {
		int i =0, j=s.length()-1;
		
		while(i<j) {
			if(s.charAt(i) != s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		
		return true;
	}
	
	
	
	public static void main(String[] args) {
		String s = "malayalam";
		
		String word = "";
		int max = 0;
		
		for (int i = 0; i < s.length(); i++) {
//			System.out.println("===========Debugging===========");
//			System.out.println(i);
			for(int j = i+1; j <= s.length(); j++) {
//				System.out.println("===========Debugging===========");
//				System.out.println("index of ("+i+" "+j+")");
				String temp = s.substring(i,j);
//				System.out.println("Temp Value: "+temp);
//				System.out.println("========================");
				
				if(isPalindrome(temp) && temp.length()>max) {
					max = temp.length();
					word = temp;
				}
			}
			
		}
	
		System.out.println("The Longest Palindrome Number is : [ "+word+" ] and Length is :"+max);
	}

}
