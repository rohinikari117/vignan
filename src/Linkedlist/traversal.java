package Linkedlist;

import java.util.*;

public class traversal {
	static class Node{
		int data;
		Node next;
	
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}
	public static void main(String arr[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Node head=null;
		Node tail=null;
		for(int i=0;i<n;i++)
		{
			int value=sc.nextInt();
			Node newnode = new Node(value);
			if(head==null)
			{
				head=newnode;
				tail=newnode;
			}
			else
			{
				tail.next=newnode;
				tail=newnode;
			}
		}
		Node temp=head;
		while(temp!=null)
		{
			System.out.println(temp.data+"");
			temp=temp.next;
		}
	
	sc.close();
	}

}
}
