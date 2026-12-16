package dsaprogram;

import java.util.Stack;

public class ValidateBraces {
	static boolean validateBraces(String s) {//[()]
		if(s.length()%2!=0) {//4 even skip it
			return false;
		}
		
		//stack for manage braces
		Stack<Character> st = new Stack<>(); // stack: [ ( 
		
		for(char x:s.toCharArray()) { // create array of [ ( ( ]
			if(x=='('||x=='{'||x=='[') { // [  ( )fail  ] fail
				st.push(x); //push [ push (
			}
			else {
				if(st.isEmpty()) { // no  no 
					return false;
				}
				
				char val = st.pop(); // pop ( pop [
				
				if((x==')'&&val!='(')||  // ) and ( false move next
				   (x==']'&&val!='[')||   //] and [ false
  				   (x=='}'&&val!='{')){
						return false;
				}
				
			}
		}
		return st.isEmpty();  //false  isempty - yes so true 
		
	}
	
	public static void main(String[] args) {
		String s = "[()]";
		
		System.out.println(validateBraces(s));
	}
}
