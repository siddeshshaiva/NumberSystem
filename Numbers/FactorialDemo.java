package Numbers;

import java.util.Scanner;

public class FactorialDemo {
	public static void main(String[] args) {
		int factorial = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number: ");
		int num = sc.nextInt();
		for (int i = 1; i <= num; i++) {
			factorial=factorial*i;
		}
		System.out.println(factorial);
	}

}
