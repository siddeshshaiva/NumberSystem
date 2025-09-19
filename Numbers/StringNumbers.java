package Numbers;

import java.util.Scanner;

public class StringNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number: ");
		int n = sc.nextInt();
		nw(n / 10000000, "crore");
		nw(n / 100000 % 100, "lakh");
		nw(n / 1000 % 100, "thousand");
		nw(n / 100 % 10, "hundred");
		nw(n % 100, "");

	}

	static void nw(int x, String st) {
		if (x == 0)
			return;
		String[] w = { " ", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven",
				"twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen" };
		String[] y = { " ", " ", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety" };

		if (x < 20)
			System.out.print(w[x] + " ");
		else
			System.out.print(y[x / 10] + " " + w[x % 10] + " ");
		System.out.print(st + " ");

	}

}
