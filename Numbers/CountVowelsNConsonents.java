package Numbers;

public class CountVowelsNConsonents {
	public static void main(String[] args) {
		String str="eductions";
		int vowels=0,consonents=0;
for(char c:str.toCharArray()) {
	if("aeiou".indexOf(c)!=-1)
		vowels++;
	else if(Character.isLetter(c))
		consonents++;
	
}
System.out.println("vowels"+vowels+",consonents"+consonents);



	}

}
