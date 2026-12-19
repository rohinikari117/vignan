package StackPrograms;

public class Stack {
	int top=-1;
	int arr[]=new int[10];
	void push(int value)
	{
		top++;
		arr[top]=value;
	}
	int pop() {
		int data=arr[top];
		top--;
		return data;
	}
	void display()
	{
		for(int i=0;i<=top;i++)
		{
			System.out.println(arr[i]);
		}
	}
	public static void main(String args[])
	{
		Stack ss=new Stack();
		ss.push(10);
		ss.push(20);
		ss.push(30);
		ss.display();
		System.out.println("popping element:" +ss.pop());
		System.out.println("After pop");
		ss.display();
	}

}
