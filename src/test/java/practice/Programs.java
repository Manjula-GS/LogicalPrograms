package practice;

import org.testng.annotations.Test;

public class Programs {
	@Test
	public void factorial() {
		int no=5;
		int fact=1;
		for(int i=no;i>=1;i--) {
			fact=fact*i;			
		}
		System.out.println(fact);
	}
	@Test
	public void reverseString() {
		String  s="Manjula";
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			System.out.print(ch);
		}
		
	}
	@Test
	public void reverseStringWithRev() {
		String s="Manjula G S";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch =s.charAt(i);
			rev=rev+ch;
		}
		System.out.println(rev);
	}
	@Test
	public void reverseSentence() {
		String s1 = "Hi Good Morning Manjula";
		String[] rev=s1.split(" ");
		for(int i=rev.length-1; i>=0; i--) {
			String s=rev[i];
			String temp="";
			for(int j=s.length()-1;j>=0;j--)
			{
				temp=temp+s.charAt(j);
			}
			System.out.println(temp+" ");
			
		}
				
	}
}
