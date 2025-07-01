package Day41;

public class Pyramid {

	public static void main(String[] args) {
		int a=5;
		 for(int i=1;i<=5;i++) {
			 for(int k=1;k<=a-i;k++) {
				 System.out.print(" ");
			 }
			 for(int j=1;j<=i;j++) {
				 if(j == 1 || j == i || i == a)
                {
					 System.out.print(" *");;
				}
				 else {
				 System.out.print(" "+j);
				 }
			 }
			 System.out.println();
		 }

	}

}
