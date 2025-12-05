package patterns;

import org.testng.annotations.Test;

public class StarPatterns {
	@Test
	public void tri() {
		System.out.println("---------------------------------------------------------------------------");
		int rows=4;
		for (int i=0; i<=rows; i++)
		{
			for (int j=0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}	

	@Test
	public void tri1(){
		System.out.println("---------------------------------------------------------------------------");
		int rows=4;
		for (int i=rows; i>=0; i--)
		{
			for (int j=0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	@Test
	public void tri2(){
		System.out.println("---------------------------------------------------------------------------");
		  int rows = 5;
	        for(int i = 1; i <= rows; i++) {
	            for(int j = 1; j <= rows-i; j++) {
	                System.out.print("  ");
	            }
	            for(int k = 1; k <= i; k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	}
	
	@Test
	public void tri3(){
		System.out.println("---------------------------------------------------------------------------");
		  int rows = 5;
	        for(int i=rows; i>=1; i--) {
	            for(int j=1; j <=rows-i; j++) {
	                System.out.print("  ");
	            }
	            for(int k=1; k<=i; k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	}
	
	@Test
	public void tri4(){
		System.out.println("---------------------------------------------------------------------------");
		  int no = 6;
	        for(int i=1; i<=no; i++) {
	            for(int j=i; j<no; j++) {
	                	System.out.print(" ");
	                }
	            for(int j=1; j<=(2*i-1); j++) {
	            	if(j==1||j==(2*i-1)||i==no) {
	            		System.out.print("*");
	            	}else {
	            		System.out.print(" ");
	            	}
	            }
	            System.out.println();
	        }
	}
	
	@Test
	public void tri5(){
		System.out.println("---------------------------------------------------------------------------");
		  int n = 5;
	        for(int i=1; i<=n; i++) {
	            for(int j=i; j <n; j++) {
	                System.out.print("  ");
	            }
	            for(int k=1; k<=(2*i-1); k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	}
	
	
	@Test
	public void sqare1(){
		System.out.println("---------------------------------------------------------------------------");
		  int no = 4;
	        for(int i=0; i<=no; i++) {
	            for(int j=0; j <=no; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	}
	
	@Test
	public void sqare2(){
		System.out.println("---------------------------------------------------------------------------");
		  int no = 4;
	        for(int i=0; i<=no; i++) {
	            for(int j=0; j <=no; j++) {
	                if(i==0||i==no||j==0||j==no) {
	                	System.out.print("* ");
	                }else {
	                	System.out.print("  ");
	                }
	            }
	            System.out.println();
	        }
	}
	
	@Test
	public void ex(){
		System.out.println("---------------------------------------------------------------------------");
		  int no =5 ;
	        for(int i=1; i<=no; i++) {
	            for(int j=1; j <=no; j++) {
	                if(j==i||j==no-i+1) {
	                	System.out.print("*");
	                }else {
	                	System.out.print(" ");
	                }
	            }
	            System.out.println();
	        }
	}
}
