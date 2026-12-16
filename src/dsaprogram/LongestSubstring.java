package dsaprogram;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
	public static void main(String[] args) {
		String s = "abcdefffabcdefgh";
		
		int j = 0, max = 0;
		String word = null ;
		//set for store the local values
		Set<Character> set = new HashSet<>();
		
		for(int i=0;i<s.length();i++) {
			
			while(set.contains(s.charAt(i))) {
				set.remove(s.charAt(j));
				j++;
			}
			
			set.add(s.charAt(i));
			
			if(set.size() > max) {
				max = set.size(); // or i-j+1
				word = s.substring(j,i+1);
			}
		}
		
		System.out.println("================================");
		System.out.println("The Largest Substring is : ["+word+"] and length is : "+max);
	}
}
