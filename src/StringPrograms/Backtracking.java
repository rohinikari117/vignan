package StringPrograms;

public class Backtracking {
	static void generate(String ans,int n)
	{
		if(ans.length()==n)
		{
			System.out.println(ans);
			return;
		}
		generate(ans+"0",n);
		generate(ans+"1",n);
	}
	public static void main(String args[])
	{
		generate("",2);
	}

}
