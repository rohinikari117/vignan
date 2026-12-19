package StringPrograms;

public class Recursion2{
	static void rec(int n) {
		if(n==0) {
			return;  //base case
		}
		rec(n-1); //recursive case
		System.out.println(n);
	}
	public static void main(String args[])
	{
		rec(5);
	}

}
