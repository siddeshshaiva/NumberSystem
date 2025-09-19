package Numbers;

public class Day {

	static String getDayName(int dd, int mm, int yy) {
		String[] dname = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };
		int[] month = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

		if (yy % 400 == 0 || (yy % 4 == 0 && yy % 100 != 0)) {
			month[2] = 29;
		}

		int y = yy - 1;
		int days = y * 365 + y / 400 + y / 4 - y / 100;

		for (int i = 1; i < mm; i++) {
			days += month[i];
		}

		days += dd;
		return dname[days % 7];
	}

	public static void main(String[] args) {

		String day = getDayName(15, 8, 1947);
		System.out.println("Day is: " + day);
	}
}
