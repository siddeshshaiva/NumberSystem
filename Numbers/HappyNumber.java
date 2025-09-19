package Numbers;

import java.util.Scanner;

public class HappyNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number: ");
		int n = sc.nextInt();
		if (isHappy(n)) {
			System.out.println(n + " is Happy");
		} else
			System.out.println(n + " is NOt Happy");
	}

	static boolean isHappy(int n) {
		while (n > 9) {
			n = sumofsquareOfDigits(n);

		}
		return n == 1 || n == 7;

	}

	static int sumofsquareOfDigits(int x) {
		int sum = 0;
		do {
			int d = x % 10;
			sum = sum + d * d;
			x = x / 10;
		} while (x != 0);
		return sum;
	}

}
