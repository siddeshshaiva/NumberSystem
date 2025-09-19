package Numbers;

public class FibonocciSe {
	public static void main(String[] args) {
		int num=10;
		int a=0;
		int b=1;
		System.out.print("fibonocii series: "+a+" "+b);
		
		for(int i=2;i<num;i++) {
			int c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
		}			
	}

}
