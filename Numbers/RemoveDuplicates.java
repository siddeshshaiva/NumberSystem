package Numbers;

import java.util.HashSet;

public class RemoveDuplicates {
	public static void main(String[] args) {
		int[] arr= {4,5,6,4,6,2,6,7,5};
		HashSet<Integer> set=new HashSet<>();
		for(int num:arr) {
			set.add(num);
			
		}
		System.out.println(set);
	}

}
