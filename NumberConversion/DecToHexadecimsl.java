package NumberConversion;

import java.util.Scanner;

public class DecToHexadecimsl {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number: ");
		int dec = sc.nextInt();
		String hx = "";
		do {
			int r = dec % 16;
			if (r < 10)
				hx = r + hx;
			else if (r == 10)
				hx = 'A' + hx;
			else if (r == 11)
				hx = 'B' + hx;
			else if (r == 12)
				hx = 'C' + hx;
			dec = dec / 16;

		} while (dec != 0);
		System.out.println(hx);

	}
}
