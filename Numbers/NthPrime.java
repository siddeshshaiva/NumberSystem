package Numbers;

public class NthPrime {
	public static void main(String[] args) {
		int count=0;
		int r=20;
		int num=1;
		
		while(count<r) {
			num++;
			if(isPrime(num))
				count++;
				
		}
		System.out.println(r+" prime number is "+num);
	}
	static boolean isPrime(int num) {
		if(num<2)
			return false;
		for(int i=2;i<=num/2;i++) {
			if(num%i==0)
				return false;
		}
		return true;
	}

}
