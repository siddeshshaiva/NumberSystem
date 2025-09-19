package Numbers;

import java.util.ArrayList;
import java.util.Scanner;

public class UniqueList {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArrayList<Integer> list = new ArrayList<>();

	        System.out.println("Enter numbers (type 0 to stop):");

	        while (true) {
	            int num = sc.nextInt();

	            if (num == 0) { 
	                break;
	            }

	            if (!list.contains(num)) {
	                list.add(num);
	                System.out.println(num + " added to list.");
	            } else 
	                System.out.println(num + " is duplicate, not added.");
	            
	        }

	        System.out.println("Final list: " + list);
	       
	    }
	}



