package NumberConversion;

import java.util.Scanner;

public class DecToBin {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.err.println("enter the number");
		int dec  = sc.nextInt();
		String bin = "";
		do {
			 int count=0;
			int r = dec % 2;
			bin = r + bin;
			if(dec==1)
				count++;
				
			dec = dec / 2;

		} while (dec != 0);
		System.out.println(bin);
		
	}

}
