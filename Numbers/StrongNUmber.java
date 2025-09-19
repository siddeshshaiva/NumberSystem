package Numbers;

public class StrongNUmber {
	public static void main(String[] args) {
		int num=145;
		int temp=num;
		int sum=0;
		while(temp>0) {
			int d=temp%10;
			int fact=1;
			for(int i=1;i<=d;i++) {
				fact=fact*i;
			}
			sum=sum+fact;
			temp=temp/10;
			
		}
		if(sum==num)
			System.out.println(num+" is strong");
		else
			System.out.println(num+" is not strong");
	}

}
