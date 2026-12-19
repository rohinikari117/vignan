package DynamicProgramming;

public class Knapsack {
	static int knap(int [] wt,int [] val,int capacity,int index)
	{
		if(index==wt.length||capacity==0)
		{
		return 0;
	    }
	int exclude=knap(wt,val,capacity,index+1);
	int include = 0;
	if(wt[index]<=capacity)
	{
		include=val[index]+knap(wt,val,capacity-wt[index],index+1);
	}
	return Math.max(include,exclude);
	}
	public static void main(String args[]) {
		int wt[]= {1,2,3};
		int val[]= {10,15,40};
		int capacity=5;
		System.out.println(knap(wt,val,capacity,0));
	}
}
