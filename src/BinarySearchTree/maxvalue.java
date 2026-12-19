package BinarySearchTree;

import java.util.Scanner;

class Node
{
	int data;
	Node left,right;
	Node(int data)
	{
		this.data=data;
	}
}
public class maxvalue {
	static Node insert(Node root,int value)
	{
		if(root==null)
		{
			return new Node(value);
		}
		if(value<root.data)
		{
			root.left=insert(root.left,value);
		}
		else if(value>root.data)
		{
			root.right=insert(root.right,value);
		}
		return root;
	}
	static int findmax(Node root) {
		while(root.right!=null)
		{
			root=root.right;
		}
		return root.data;
	}
	static void inorder(Node root)
	{
		if(root==null)
			return;
		inorder(root.left);
		System.out.println(root.data+" ");
		inorder(root.right);
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Node root=null;
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			root=insert(root,sc.nextInt());
		}
		inorder(root);
		System.out.println("maximum value:" + findmax(root));
	}
}
