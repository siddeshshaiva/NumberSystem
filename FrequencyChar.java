package StreamPack;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyChar {
	public static void main(String[] args) {
	String str="proramming";
	
	Map<Character,Long>freq=str.chars()
			.mapToObj(c->(char)c)
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	
	freq.forEach((k,v)->System.out.println(k+":"+v));
	
	System.out.println("-----------------");
	
	
	
	String str1="The increasing reliance on battery technology \r\n"
			+ "across industries such as renewable energy, electric vehicles, \r\n"
			+ "and portable electronics underscores the importance of robust \r\n"
			+ "analysis and optimization of battery systems. Battery-centric \r\n"
			+ "analysis focuses on understanding key parameters";
	
	Map<Character,Long> freq1=Arrays.stream(str1.split(" "))
			.collect(Collectors.groupingBy(s->s.charAt(0),Collectors.counting()));
	freq1.forEach((k,v)->System.out.println(k+":"+v));
	
	System.out.println("-------------------------");
	
	Map<Character,List<String>> freq2=Arrays.stream(str1.split(" "))
			.collect(Collectors.groupingBy(s->s.charAt(0)));
	freq2.forEach((k,v)->System.out.println(k+":"+v));
	
	System.out.println("-------------------------");

	
	//frequency of each element in the array
	int[] arr= {1,3,4,5,6,4,3,2,1,6,8,7,4,7};
	
	Map<Integer,Long> freq3=Arrays.stream(arr)
			.boxed()
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	//.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	//.collect(Collectors.groupingBy(Function.identity(),TreeMap::new,Collectors.counting()));
	freq3.forEach((k,v)->System.out.println(k+":"+v));
	
	System.out.println("-------------------------");

	
	//remove duplicates from array
	
	int[] Values= {1,3,4,5,6,4,3,2,1,6,8,7,4,7};
	
	System.out.println(Arrays.toString(Values));
	
	Values=Arrays.stream(Values)
			.distinct()
			.toArray();
	
	System.out.println(Arrays.toString(Values));
	
	System.out.println("-------------------------");

	
	//nth Biggest Number in Array
int[] Values1= {1,3,4,5,6,4,3,2,1,6,8,7,4,7};
	
	System.out.println(Arrays.toString(Values1));
	int n=3;
	
	int big=Arrays.stream(Values1)
			.distinct()
			.boxed()
			.sorted(Comparator.reverseOrder())
			.skip(n-1)
			.findFirst()
			.orElse(0);	
	System.out.println(n+"th biggest is "+big);
	
	System.out.println("-------------------------");

	
	
	}
	

}
