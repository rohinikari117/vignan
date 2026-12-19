package DynamicProgramming;

public class Minclimbstairs {
	
	public static void main(String args[])
	{
		int arr[]= {1,3,5,7,9};
		int prev1=0;
		int prev2=0;
		for(int i=2;i<=arr.length;i++)
		{
			int curr=Math.min(prev1+arr[i-1],prev2+arr[i-2]);
		prev2=prev1;
		prev1=curr;
		}
		System.out.println(prev1);
	}
}
