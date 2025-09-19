package NumberConversion;

import java.util.Scanner;

public class NumLogic {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:");
		int n = sc.nextInt();
		int term=1;
		System.out.println(term+" ");
		
		for(int i=2;i<=n;i++) {
			if(term%2==0) 
				term*=2;
			else
				term+=1;
			System.out.println(term+" ");
				
			
			
		}
		
		
	}
}
