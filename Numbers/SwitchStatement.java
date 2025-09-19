package Numbers;

import java.util.Scanner;

public class SwitchStatement {
	public static void main(String[] args) {
		System.out.println("enter the fruit:");
		Scanner sc = new Scanner(System.in);
		String fruit = sc.next();

		switch (fruit) {
		case "mango":
			System.out.println("it is a king of fruit");

			break;
		case "Apple":
			System.out.println("it is a red fruit");
			break;
		case "orange":
			System.out.println("it is a citric fruit");
			break;
		case "Banana":
			System.out.println("it is a sedless fruit");
			break;

		default:
			System.out.println("please enter a valid fruit");

		}

	}
}
