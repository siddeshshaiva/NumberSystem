package Numbers;

import java.security.PublicKey;
import java.util.Scanner;

public class PrimeDemo {
	public static void main(String[] args) {

		for (int i = 10; i <= 40; i++) {
			if (isPrime(i))
				System.out.print(i + " ");

		}
	} 

	public static boolean isPrime(int num) {

		if (num <= 1)
			return false;
		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;
	}
}
