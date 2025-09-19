package Numbers;

public class Diffrence {
	public static void main(String[] args) {
		int n=23148;
		int esum=0;
		int osum=0;
		while(n!=0) {
			int d=n%10;
			if(d%2==0) {
				esum+=d;
			}
			else
				osum+=d;
		n=n/10;	
		}
		
		System.out.println(esum-osum);
	}
	

}
