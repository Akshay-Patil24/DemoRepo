//		1 
//		0 1 
//		1 0 1 
//		0 1 0 1 
//		1 0 1 0 1 
//		0 1 0 1 0 1 

package Day41;

public class Pattern3 {

	public static void main(String[] args) {
		int a=5;
		int num=1;
				
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
			
			 System.out.print(" "+j);
			 break;
		
			}
			
			 System.out.println();
			
		}

	}

}
