package StringPrograms;

public class Pallindromerec {
	static boolean pallin(String s,int left,int right)
	{
		if(left>=right) {
			return true;
		}
		if(s.charAt(left)!=s.charAt(right)){
			return false;
		}
		return pallin(s, left+1,right-1);
	}
	public static void main(String args[])
	{
		String s="madam";
		if (pallin(s, 0, s.length()-1))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("No");
		}
	}

}
