package Numbers;

public class Fibonocii {
	public static void main(String[] args) {	
	int n=7;
	int a=0;
	int b=1;
	int count=2;
	
	while(count<=n) {
		System.out.print(a+" ");
		int temp=b;
		b=a+b;
		a=temp;
		count++;
		
	}
	System.out.println(b);
	
		

}
}
