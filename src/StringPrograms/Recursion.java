package StringPrograms;

public class Recursion {
	static void rec(int n) {
		if(n==0) {
			return;  //base case
		}
		System.out.println(n);
		rec(n-1); //recursive case
	}
	public static void main(String args[])
	{
		rec(5);
	}

}
