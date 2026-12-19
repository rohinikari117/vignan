package StringPrograms;

public class Factorial {
	static int  fac(int n)
	{
		if (n==0 || n==1)
		{
			return 1;
		}
		return n*fac(n-1);
	}
public static void main(String args[])
{
	int f=fac(5);
	System.out.println(f);
}
}