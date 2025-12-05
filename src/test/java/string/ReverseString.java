package string;

import org.testng.annotations.Test;

public class ReverseString {
	@Test
	public void reverse_String() {
		String s="Manjula";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			rev=rev+ch;
		}
		System.out.println(rev);

	}
	
	@Test	
	public void reverseStringWithoutReversingSpace() {
		String s="I Love My India";
		String str=s.replace(" ", "");
		int index=str.length()-1;
		for(int i=0; i<=s.length()-1;i++) {
			if(s.charAt(i)==' ') {
				System.out.print(' ');
			}else {
				System.out.print(str.charAt(index--));
			}
		}System.out.println();
	}
	@Test	
	public void reverseSentence1() {
		String s="I Love My India";
		String str=s.replace(" ", "");
		int index=str.length()-1;
		for(int i=0; i<=s.length()-1;i++) {
			if(s.charAt(i)==' ') {
				System.out.print(' ');
			}else {
				System.out.print(str.charAt(index--));
			}
		}System.out.println();
	}
	
	@Test	
	public void reverseSentenceAndOneWord() {
		String s="Hi Good Morning Manjula";
		String[] str=s.split(" ");
		String result="";
		String rev="";
		for(int i=str.length-1;i>=0;i--) {
			if(str[i].equals("Good")) {
				for(int j=str[i].length()-1;j>=0;j--) {
					rev=rev+str[i].charAt(j);
				}result=result+rev+" ";
			}else {
				result=result+str[i]+" ";
			}
			}
		System.out.println(result);
		}
	
	@Test
	public void factorial() {
		String str="My Name Is Manjula";
		String[] s= str.split(" ");
		String m="";
		for(int i=0; i<=s.length-1;i++) {
			String k=s[i];
			m=m+k.charAt(0)+" ";
		}System.out.println(m);
	}	
	
	@Test
	public void reverseSentence() {
		String s="My Name is Shashikiran";
		String[] str=s.split(" ");
		String rev="";
		for(int i=str.length-1;i>=0;i--) {
					rev=rev+str[i]+" ";
			}System.out.println(rev);
			}
	
	@Test
	 public void sumOfDigits()
	 {
	  String s1 = "Welcome2IBM2025";
	  char[] ch = s1.toCharArray();
	  int digit = 0;
	  for (int i = 0; i < ch.length; i++)
	  {
	   if (Character.isDigit(ch[i])) {
	   digit = digit + (ch[i] - '0');
	   }
	  }
	  System.out.println(digit);
	 }
}
