5package StackPrograms;

import java.util.Scanner;

public class customstack {
	static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
			next=null;
	}
}
	static Node top=null;
	static void push(int x)
	{
		Node newnode=new Node(x);
		newnode.next=top;
		top=newnode;
	}
	static void pop()
	{
		if(top==null)
		{
			System.out.println("stack empty");
			return;
		}
		System.out.println("removed:"+top.data);
		top=top.next;
	}
	static void display() {
		Node temp=top;
		while(temp!=null)
		{
			System.out.println(temp.data+"");
			temp=temp.next;
		}
		System.out.println();
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			push(sc.nextInt());
		}
		display();
		pop();
		display();
		sc.close();
	}
}
