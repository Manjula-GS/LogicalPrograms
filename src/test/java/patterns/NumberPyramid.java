package patterns;

import org.testng.annotations.Test;

public class NumberPyramid {
	@Test
	public void main() {
		int row=4;
		int num=1;
		for (int i=1; i<=row;i++) {
			for(int j=i;j<row;j++) {
				
				System.out.print(i+" ");
				
			}
			System.out.println();
		}

	}
	
	@Test

	public void pyamid2RemoveLastStar() {
		int row=4;
		for (int i=1; i<=row; i++) {
			for (int j=i;j<row; j++) {
				System.out.print("  ");
			}
				for (int k=1; k<=(2*i)-1;k++) {
					if(k==7)continue;
					System.out.print("* ");
				}
				System.out.println();
		}

	}

}
