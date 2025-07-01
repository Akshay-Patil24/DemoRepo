package pageObjects;

public class ReverseNumber {

	public static void main(String[] args) {
		int a=123;
		int num=a;
		int rev=0;
		for(int i=1;a>0;i++) {//123 12 1
			int b=a%10;//3 2 1
			rev=rev*10+b;// 3 32 321
			a=a/10;//12 1 0
		}
		if(rev==num) {
			System.out.println("Its Palindrome");
		}
		else {
			System.out.println("Its not Palindrome");
		}

		
	}

}
