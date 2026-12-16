package dsaprogram;

public class CommonPrefix {
	public static void main(String[] args) {
		String[] str = {"apple","application","apply"};
		
		String prefix = str[0];
		
		for(int i=0;i<str.length;i++) {
			while(!str[i].startsWith(prefix)) {
				prefix = prefix.substring(0,prefix.length()-1);
				if(prefix.isEmpty()) {
					System.out.println(" ");
					return;
				}
				
			}
		}
		
		System.out.println("The Common Prefix is: "+prefix);
	}
}
