package assignment;

public class SumOfElements {

	public static void main(String[] args) {
		int[] numbers= {10,20,30,40,50,60};
		int sum=0;
		for (int num:numbers) {
			sum+=num;
		}
		System.out.println("sum of all the elements: "+sum);
		
	}

}
