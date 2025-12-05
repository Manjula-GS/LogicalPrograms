package assignment;

public class Minelement {

	public static void main(String[] args) {
		 int[] numbers = {45, 22, 78, 13, 56, 89, 10};

	        // Assume the first element is the minimum
	        int min = numbers[0];

	        // Loop through the array to find the minimum
	        for (int i = 1; i < numbers.length; i++) {
	            if (numbers[i] < min) {
	                min = numbers[i];
	            }
	        }
	        System.out.println("Minimum element in the array: " + min);
	}

}
