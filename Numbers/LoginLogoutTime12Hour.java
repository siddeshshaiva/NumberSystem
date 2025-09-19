package Numbers;

import java.util.Scanner;

public class LoginLogoutTime12Hour {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter login time (hour minutes AM/PM): ");
		int loginHour = sc.nextInt();
		int loginMinute = sc.nextInt();
		String loginAmPm = sc.next().toUpperCase();

		System.out.print("Enter logout time (hour minutes AM/PM): ");
		int logoutHour = sc.nextInt();
		int logoutMinute = sc.nextInt();
		String logoutAmPm = sc.next().toUpperCase();

		if (loginAmPm.equals("PM") && loginHour != 12) {
			loginHour += 12;
		} else if (loginAmPm.equals("AM") && loginHour == 12) {
			loginHour = 0;
		}

		if (logoutAmPm.equals("PM") && logoutHour != 12) {
			logoutHour += 12;
		} else if (logoutAmPm.equals("AM") && logoutHour == 12) {
			logoutHour = 0;
		}

		int loginTotalMinutes = loginHour * 60 + loginMinute;
		int logoutTotalMinutes = logoutHour * 60 + logoutMinute;

		if (logoutTotalMinutes < loginTotalMinutes) {
			logoutTotalMinutes += 24 * 60;
		}

		int duration = logoutTotalMinutes - loginTotalMinutes;
		int hours = duration / 60;
		int minutes = duration % 60;

		System.out.println("Total time logged in: " + hours + " hours " + minutes + " minutes");

	}
}
























