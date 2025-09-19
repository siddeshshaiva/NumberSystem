//package Numbers;
//
//class Date {
//    int dd;
//    int mm;
//    int yy;
//    int[] month = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
//
//    public Date(int dd, int mm, int yy) {
//        if (yy % 400 == 0 || (yy % 4 == 0 && yy % 100 != 0)) {
//            month[2] = 29; 
//        }
//        this.dd = dd;
//        this.mm = mm;
//        this.yy = yy;
//    }
//
//    int noOfDays() {
//        int y = yy - 1;
//        int days = y * 365 + y / 400 + y / 4 - y / 100;
//        
//        for (int i = 1; i < mm; i++) {
//            days += month[i];
//        }
//        
//        days += dd;
//        return days;
//    }
//}
//
//public class DaysCount {
//    public static void main(String[] args) {
//        Date dt1 = new Date(15, 8, 1947);
//        System.out.println("Days till 15-08-1947: " + dt1.noOfDays());
//        
//        Date dt2 = new Date(10, 9, 2025);
//        System.out.println("Days till 10-09-2025: " + dt2.noOfDays());
//        
//        int diff = dt2.noOfDays() - dt1.noOfDays();
//        System.out.println("Difference in days: " + diff);
//    }
//}

package Numbers;

class Date {
	int dd;
	int mm;
	int yy;
	int[] month = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

	public Date(int dd, int mm, int yy) {

		if (yy % 400 == 0 || (yy % 4 == 0 && yy % 100 != 0)) {
			month[2] = 29;
			this.dd = dd;
			this.mm = mm;
			this.yy = yy;

		}
	}

	int noOfDays() {
		int y = yy - 1;
		int days = y * 365 + y / 400 + y / 4 - y / 100;
		for (int i = 1; i < mm; i++) {
			days += month[i];
		}
			days += dd;

		
		return days;
	}

}

public class DaysCount {
	public static void main(String[] args) {
		Date dt1 = new Date(15, 8, 1947);
		System.out.println(dt1.noOfDays());
		Date dt2 = new Date(10, 9, 2025);
		System.out.println(dt2.noOfDays());
		int diff = dt2.noOfDays() - dt1.noOfDays();
		System.out.println(diff);

	}

}
