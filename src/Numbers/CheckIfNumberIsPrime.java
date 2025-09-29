package Numbers;

public class CheckIfNumberIsPrime {
	
	public static void checkIfNumberIsPrime(int num)
	{
		if(num<=1)
		{
			System.out.println(num+" is not a prime number");
		}
		boolean flag =true;
		for(int i=2;i<=Math.sqrt(num);i++)
		{
			if(num%i==0)
			{
				System.out.println(num+" is not a prime number");
				flag=false;
				break;
			}
		}
		if(flag)
		{
			System.out.println(num+" is a prime number");
		}
		
	}

	public static void main(String[] args) {
		
		checkIfNumberIsPrime(2);
		checkIfNumberIsPrime(9);
		checkIfNumberIsPrime(101);

	}

}
