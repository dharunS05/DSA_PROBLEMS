package dsaprogram;

public class ValidIPV4 {
	 public static boolean isvalidIPV4(String ip) {
		String[] parts = ip.split("\\.");
		
		// check whether a ip is 4 part  like this 190.0.70.12 
		if(parts.length != 4) {
//			System.out.println("1");
			return false;
		}
		
		for(String part:parts) {
			//it's checks whether zero or within 3 digit
			if(part.length()==0 || part.length() > 3) {
//				System.out.println("2");
				return false;
			}
			
			// it check the invalid address like 01.00 
			if((part.length() > 1) && part.charAt(0)=='0') {
				System.out.println("3");
				return false;
			}
			
			// it checks the whether a ipv4 digit or not
			for(int i = 0; i < part.length(); i++) {
				if(!Character.isDigit(part.charAt(i))) {
//					System.out.println("4");
					return false;
				}
			}
			
			int val = Integer.parseInt(part);
			if(val > 255) {
//				System.out.println("5");
				return false;
			}
			
			
		}
		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(isvalidIPV4("192.0.0.1"));
		System.out.println(isvalidIPV4("192.01.0.1"));
		System.out.println(isvalidIPV4("192.0.0"));
		System.out.println(isvalidIPV4("292.0.0.255"));
		System.out.println(isvalidIPV4("192.12.80.11"));
	}
}
