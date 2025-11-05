package StreamPack;

public class Vowel {
	public static void main(String[] args) {
		String str="Rama And Seeta";
		int vc=0;
		for(Character ch:str.toCharArray()) {
			if("AEIOUaeiou".indexOf(ch)>0)
				vc++;
		}
		System.out.println("Number of Vowels "+vc);
		
		long vcount=str.chars()
				.filter(ch->"AEIOUaeiou".indexOf(ch)>0)
				.count();
		System.out.println("Number of Vowels "+vcount);
		
		 long consonantCount = str.chars()
	                .filter(ch -> Character.isLetter(ch) && "AEIOUaeiou".indexOf(ch) ==-1)
	                .count();
		 System.out.println("Number of Consonants: " + consonantCount);
	}

}
