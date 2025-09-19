package Numbers;

public class ReverseNum {
	public static void main(String[] args) {
		int num = 1234567;

		System.out.println();
		while (num > 0) {
			int reverse = num % 10;
			System.out.println(reverse);
			num = num / 10;
		}

	}

}
