package StringPrograms;

public class stringpalindrome {
	public static void main(String arr[])
	{
		String str="madam";
		char[] a=str.toCharArray();
		int left=0;
		int right=a.length-1;
		while(left<right)
		{
		char temp=a[left];
		a[left]=a[right];
		a[right]=temp;
		left++;
		right--;

		}
	if(str.equals(a))
	{
		System.out.println("palindrome");
	}
	
	}

}
