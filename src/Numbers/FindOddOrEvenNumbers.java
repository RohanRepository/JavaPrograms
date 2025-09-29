package Numbers;

public class FindOddOrEvenNumbers {
	
	public static void findOddOrEvenNumber(int number)
	{
		if(number%2==0)
		{
			System.out.println(number+" is even");
		}
		else
		{
			System.out.println(number+" is odd");
		}
	}

	public static void main(String[] args) {
		
		findOddOrEvenNumber(8);
		findOddOrEvenNumber(3);

	}

}
