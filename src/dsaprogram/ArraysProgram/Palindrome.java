package dsaprogram.ArraysProgram;

public class Palindrome {
	public static boolean revPalindrome(String s,int st,int end) {
		if(st>=end) {
			return true;
		}
		
		if(s.charAt(st) != s.charAt(end)) {
			return false;
		}
		System.out.println("start value:"+st+" end value: "+end+" String:"+s);
		return revPalindrome(s,st+1,end-1);
	}
	
	public static void main(String[] args) {
		String word = "malayalam";
		System.out.println(revPalindrome(word,0,word.length()-1));
		
		
	}
}


