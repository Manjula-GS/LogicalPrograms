package string;

public class Palindrome {
	public static void main(String[] args) {
		
	String s="Mom";
	String rev="";
	for(int i=s.length()-1;i>=0;i--) {
		char ch=s.charAt(i);
		rev=rev+ch;
	}
	System.out.println(rev);
	
	if(rev.equals(s)) {
		System.out.println(s+" Given String is palindrom");
	}
	else {
		System.out.println(s+" Given String is not palindrom");
	}
}
}
