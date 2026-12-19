package StringPrograms;

public class Sumofrec {
	static int digits(int n)
	{
		if(n==0)
		{
			return 0;
		}
		return (n%10)+digits(n/10);
		
	}
	public static void main(String arr[])
	{
		System.out.println(digits(1234));
	}

}
