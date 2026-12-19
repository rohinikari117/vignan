package DynamicProgramming;
public class Climbcost {
	public static void main(String args[]) 
	{
		int cost[]= {12,20,30};
	    int n=cost.length;
		int dp[]=new int[cost.length+1];
		dp[0]=cost[0];
		dp[1]=cost[1];
		for(int i=2;i<=cost.length-1;i++)
		{
			dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
		}
		int x=Math.min(dp[n-1],dp[n-2]);
		System.out.println("minimum cost:" +x);
	}
}
