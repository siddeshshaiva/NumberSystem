package NumberConversion;

import java.util.Scanner;

public class Count0s {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:");
		int n = sc.nextInt();
		int count = 0;
//		if (n == 0)
//			count = 1;
//		else {
			while (n > 0) {
				if (n % 10 == 0)
					count++;
				n = n / 10;
			}
		//}
		System.out.println(count);
	}

}
