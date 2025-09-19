package Numbers;

public class ReverseOddDigits {
	public static void main(String[] args) {
		int number = 123456789;

		System.out.print("Odd digits in reversed number: ");
		while (number != 0) {
			int digit = number % 10;
			if (digit % 2 != 0)
				System.out.print(digit + " ");
			number /= 10;
		}
	}
}
