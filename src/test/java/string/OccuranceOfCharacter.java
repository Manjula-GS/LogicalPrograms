package string;

import java.util.LinkedHashMap;

import org.testng.annotations.Test;

public class OccuranceOfCharacter {
	@Test

	public void main() {
		String s="aabbabac";
		LinkedHashMap<Character, Integer> hm=new LinkedHashMap<Character, Integer>();
		for (int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(hm.containsKey(ch)) {
				hm.put(ch, hm.get(ch)+1);
			}else 
				hm.put(ch, 1);
		}
		System.out.println(hm);

	}

}
