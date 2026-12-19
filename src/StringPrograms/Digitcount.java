package StringPrograms;

public class Digitcount {
	static int digits(int n)
	{
		if(n==0)
		{
			return 0;
		}
		return 1+digits(n/10);
		
	}
	public static void main(String arr[])
	{
		System.out.println(digits(12345));
	}

}
