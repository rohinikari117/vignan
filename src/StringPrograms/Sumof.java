package StringPrograms;

public class Sumof {
	static int sum(int n)
	{
		int s=0;
		if (n==0)
		{
			return 0;
		}
		s=n+sum(n-1);
		return s;
		
	}
	public static void main(String args[])
	{
		int su=sum(5);
		System.out.println(su);
	}

}
