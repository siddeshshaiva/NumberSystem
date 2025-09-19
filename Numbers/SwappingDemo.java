package Numbers;

import java.util.Scanner;

public class SwappingDemo {
	public static void main(String[] args) {
				
		int a=5;	
		int b=10;
		System.out.println("before swapping:a= "+a+"b= "+b );
		
		a=a+b;//15
		b=a-b;//5
		a=a-b;//10
		System.out.println("after swapping:a= "+a+"b= "+b );
		
	}

}
