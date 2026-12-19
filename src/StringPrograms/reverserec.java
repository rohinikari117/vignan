package StringPrograms;

public class reverserec {
	static int digits(int n,int result)
	{
		if(n==0)
		{
			return result;
		}
		return digits(n/10,result*10+n%10);
		
	}
	public static void main(String arr[])
	{
		System.out.println(digits(1234,0));
	}

}
