package Numbers;

public class LargestEleInArray {
	public static void main(String[] args) {
		int[] arr= {5,8,3,4,1};
		int largest=arr[0];
		for(int num:arr) {
			if(num>largest)
				largest=num;
			
		}
		System.out.println(largest);
		
	}

}
