package string;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PrintDuplicate2 {

	public static void main(String[] args) {
		String s="aabbabac";
		LinkedHashMap<Character, Integer> lh=new LinkedHashMap<Character, Integer>();
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
					if(lh.containsKey(ch)) {
						lh.put(ch, lh.get(ch)+1);
					}
					else
						lh.put(ch, 1);
					for (Entry<Character, Integer> map:lh.entrySet()) {
						if(map.getValue()>1) {
							System.out.print(map.getKey());
						}
					}
		}
	}

}
