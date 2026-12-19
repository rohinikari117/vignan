package Arrayprograms;

public class Updateoperation {
	public static void main(String args[])
	{
		int arr[]= {10,20,30,40};
		int position=2;
		int value=100;
		arr[position]=value;
		for(int i=0;i<=arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
}
