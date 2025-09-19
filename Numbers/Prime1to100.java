package Numbers;

import java.util.ArrayList;

public class Prime1to100 {
	public static void main(String[] args) {

		ArrayList<Integer> prime = new ArrayList<Integer>();
		for (int num = 2; num <= 100; num++) {
			boolean isPrime = true;
			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					isPrime = false;

				}
			}
			if (isPrime) {
				prime.add(num);

			}
		}
		System.out.println(prime);
		System.out.println(prime.size());

	}
}
