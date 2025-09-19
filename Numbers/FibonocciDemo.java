package Numbers;

import java.util.Scanner;

public class FibonocciDemo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				System.out.println("enter number");
		int num=sc.nextInt();
		
		int first=0;
		int second=1;
		 int sum=0;
		
		
		System.out.println("Fibonocci Series: ");
		for(int i=1;i<=num;i++) {
			System.out.println(first+" ");
			int next=first+second;
			first=second;
			second=next;
			
		}
		sum=first+second;
		sum++;
		System.out.println(num+" sum is "+sum);
	}

}
