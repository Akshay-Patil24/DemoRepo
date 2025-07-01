package pageObjects;

public class ArmStrong {

	public static void main(String[] args) {
	  int a=1634;//4
	  int num=a;
	  int count=0;
	  int rev=0;
	  for(int i=1;a>0;i++) {
		int b=a%10;
		count++;
		a=a/10;
	  }
	  for(int i=1;num>0;i++) {//1634 
		  int p=1;
			int n=num%10;//4
		    for(int j=1;j<=count;j++) {
		    	p=p*n;//4 16 
		    }
		    rev=rev+p;
			num=num/10;
	}
	  System.out.println(rev);
	}

}
