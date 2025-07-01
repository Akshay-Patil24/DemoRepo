package Day41;

public class MergeArray {

	public static void main(String[] args) {
		int a[]= {1,2};
		int b[]= {3,4};
		int i;
		int j;
		int c[]=new int[a.length+b.length];
		
		for( i=0;i<=a.length-1;i++) {
			
			c[i]=a[i];
		}
    for( i=0;i<=b.length-1;i++) {
			
			c[i+a.length]=b[i];
		}
    
    for( i=0;i<=c.length-1;i++) {
		
		System.out.print(c[i]+" ");
	}
		
		
		
	}

}
