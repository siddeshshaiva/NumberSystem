package Numbers;

import java.util.Scanner;

public class ClockAngle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter hour (1-12): ");
		int hour = sc.nextInt();
		System.out.print("Enter minutes (0-59): ");
		int minutes = sc.nextInt();

		double hourAngle = 30 * hour + 0.5 * minutes;
		double minAngle = 6 * minutes;

		double angle = hourAngle - minAngle;
		if (angle < 0)
			angle = angle * -1;
		else if (angle > 180)
			angle = 360 - angle;

		System.out.println("Least angle = " + angle + " degrees");
	}
}
