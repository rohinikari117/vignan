package Arrayprograms;

public class MergeArrays {
	public static void main(String args[])
	{
		int a[]= {1,2,3,4};
		int b[]= {5,6,7,8};
		int c[]=new int[a.length+b.length];
		int index=a.length;
		for (int i=0;i<=a.length-1;i++)
		{
			c[i]=a[i];
		}
		for (int j=0;j<=b.length-1;j++)
		{
			c[index]=b[j];
			index++;
		}
		for(int k=0;k<=c.length-1;k++)
		{
			System.out.println(c[k]);
		}
	}
}
