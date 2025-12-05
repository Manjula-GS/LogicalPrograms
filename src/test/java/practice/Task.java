package practice;

import org.testng.annotations.Test;

public class Task {
	@Test
	public void sampleTest() {
		
		String input = "ab2#b$c&";
		int AC = 0;
        int DC = 0;
        int SC = 0;
        
        StringBuilder alpha = new StringBuilder();
        StringBuilder digits = new StringBuilder();
        StringBuilder specialChars = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                DC++;
                digits.append(ch).append(" ");
            }else if (Character.isLowerCase(ch)) {
                AC++;
                alpha.append(ch).append(" ");
            }else if (!Character.isLetter(ch)) {
                SC++;
                specialChars.append(ch).append(" ");
            }
            
        }
        
        System.out.println("Input string: " + input);
        System.out.println("Number of digits: " + DC);
        System.out.println("Digits: " + digits.toString());
        
        System.out.println("Number of alphabets: " + AC);
        System.out.println("Alphabets: " + alpha.toString());

        System.out.println("Number of special characters: " + SC);
        System.out.println("Special characters: " + specialChars.toString());
	}
	
	@Test
	public void reverseWithoutReversingSpace() {
		String s="Hi Good Morning Manjula";
		String s1=s.replace(" ", "");
		int index=s1.length()-1;
		for(int i=s.length()-1;i>=0;i--) {
			if(s.charAt(i)==' ') {
				System.out.print(" ");
			}
			else {
				System.out.print(s1.charAt(index--));
			}
		}
		
	}
	@Test
	public void stringArray() {
		String[] words = {
	            "apple", "orange", "grapes",
	            "level", "malayalam", "nayan", "racecar",
	            "jackfruite", "mango"
	        };

	        String LW = "";
	        String SP = null;

	        for (String word : words) {
	            if (word.length() > LW.length()) {
	            	LW = word;
	            }
	            if (isPalindrome(word)) {
	                if (SP == null || word.length() < SP.length()) {
	                	SP = word;
	                }
	            }
	        }

	        System.out.println("Largest word         : " + LW);
	        System.out.println("Smallest palindrome  : " + SP);
	    }

	    public static boolean isPalindrome(String s) {
	        int i = 0, j = s.length() - 1;
	        while (i < j) {
	            if (s.charAt(i) != s.charAt(j)) {
	                return false;
	            }
	            i++;
	            j--;
	        }
	        return true;
	    }
	}

