package Numbers;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		String str1="live red";
		String str2=" evli der";
		 
		str1=str1.replace("\s", "").toLowerCase();
		str2=str2.replace("\s", "").toLowerCase();
		
		char[] arr1=str1.toCharArray();
		char[] arr2=str2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1,arr2)) 
			System.out.println("is Anagram");
			else 
				System.out.println("not Anagram");
		}
	}


