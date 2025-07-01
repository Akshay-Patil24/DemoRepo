package Day41;

public class Patern2 {

	public static void main(String[] args) {
		int a=6;
		for(int i=1;i<=a;i++) {
			for(int j=1;j<=a;j++) {
				
				 if(i==1 || i==6 || j==i   ){
					 
					System.out.print(" *");
				}
			
				
			}
			System.out.println();
		}
         
	}

}
