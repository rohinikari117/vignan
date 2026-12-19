package BinaryTree;
class Node
{
	int data;
	Node left,right;
	Node(int data)
	{
		this.data=data;
	}
}
public class Preorder {
	static void pre_order(Node root)
	{
		if(root==null)
		{
			return;
		}
		System.out.println(root.data+" ");
		pre_order(root.left);
		pre_order(root.right);
	}
	public static void main(String args[])
	{
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		System.out.println("Preorder:");
		pre_order(root);
	}
}
