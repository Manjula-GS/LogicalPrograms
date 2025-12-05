package string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class PrintDuplicate {
	@Test
	public void main() {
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
						if(map.getValue()==1) {
							System.out.print(map.getKey()+" "+map.getValue()+" ");
						}
					}
		}
	}	
	@Test
	
	public void DuplicatePositions () {
		{
	        // Step 1: Create a char array from the string
	        String input = "fdghgggjjj";
	        char[] data = input.toCharArray();

	        // Step 2: Use a HashMap to store character -> list of positions
	        Map<Character, List<Integer>> positions = new HashMap<Character, List<Integer>>();

	        // Step 3: Populate the map with character positions
	        for (int i = 0; i < data.length; i++) {
	            char c = data[i];
	            positions.computeIfAbsent(c, k -> new ArrayList<>()).add(i);
	        }

	        // Step 4: Print duplicate characters and their positions
	        System.out.println("Duplicate characters and their positions:");
	        for (Map.Entry<Character, List<Integer>> entry : positions.entrySet()) {
	            List<Integer> idxs = entry.getValue();
	            if (idxs.size() > 1) {
	                System.out.println("'" + entry.getKey() + "' found at positions " + idxs);
	            }
	        }
	    }
	}

}
