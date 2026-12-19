package BinarySearchTree;
public class Ancestors {
	static class Node
	{
		int data;
		Node left,right;
		Node(int data)
		{
			this.data=data;
		}
	}
	static Node lca(Node root,int a,int b)
	{
		if(root==null)
			return null;
		if(a<)
	}
	public static void main(String args[])
	{
		Node root=new Node(50);
		root.left=new Node(30);
		root.right=new Node(70);
		root.left.left=new Node(20);
		root.left.right=new Node(40);
		root.right.left=new Node(60);
		root.right.right=new Node(80);
		if(isBST(root,Long.MIN_VALUE,Long.MAX_VALUE))
		{
			System.out.println("Valid BST");
		}
		else {
			System.out.println("invalid BST");
		}
	}
}
