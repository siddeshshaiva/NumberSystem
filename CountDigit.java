package StreamPack;

public class CountDigit {
	public static void main(String[] args) {
		
	
	String str="siddesh123345@gmail.com";
	
	long dcount=str.chars()
			.filter(Character::isDigit)
			.count();
	System.out.println("Number of Digits "+dcount);
	
	long scount=str.chars()
			.filter(Character::isDigit)
			.map(d->d-48)
			.sum();
	System.out.println("sum of digits "+scount);
	
	long dprod=str.chars()
			.filter(Character::isDigit)
			.map(d->d-48)
			.reduce(1, (a,b)->a*b);
	System.out.println("produt of digits "+dprod);
	
	long scc=str.chars()
			.filter(ch->!Character.isLetterOrDigit(ch))
			.count();
	System.out.println("num of special characters "+scc);
	
	 str.chars()
		.filter(c->!Character.isLetterOrDigit(c))
		.forEach(c->System.out.print((char)c+" "));
	 
	 System.out.println("------------------------------------");
	 
	 int x=143;
	 int sumOfDigits=String.valueOf(x)
			 .chars()
			 .map(d->d-48)
			 .sum();
	 System.out.println("sum of digits "+sumOfDigits);
	 
	 int big=String.valueOf(x)
			 .chars()
			 .map(d->d-48)
			 .max()
			 .orElse(0);
	 
	 int small=String.valueOf(x)
			 .chars()
			 .map(d->d-48)
			 .min()
			 .orElse(0);
	 
	 int product=String.valueOf(x)
			 .chars()
			 .map(d->d-48)
			 .reduce(1,(a,b)->a*b);
	 
	 System.out.println("BIg "+big);
	 System.out.println("small "+small);
	 System.out.println("product "+product);
	 
	 int n=153;
	 boolean isArmstrong=String.valueOf(n)
			 .chars()
			 .map(d->d-48)
			 .map(d->d*d*d)
			 .sum()==n;
	 System.out.println(n+" is Armstrong "+isArmstrong);
	 
	
	 
	 
	}

}
