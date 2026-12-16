package dsaprogram;

public class Permutation {
	
	    public static void main(String[] args) {
	        String str = "ABC";
	        generatePermutations(str, "");
	    }

	    public static void generatePermutations(String remaining, String current) {
	        // Base case: when no characters are left, print the built permutation
	        if (remaining.isEmpty()) {
	            System.out.println(current);
	            return;
	        }

	        for (int i = 0; i < remaining.length(); i++) {
	            // Pick the i-th character
	            char chosen = remaining.charAt(i);

	            // Form the remaining string without the chosen character
	            String rest = remaining.substring(0, i) + remaining.substring(i + 1);

	            // Recurse with updated strings
	            generatePermutations(rest, current + chosen);
	        }
	    }
	}


