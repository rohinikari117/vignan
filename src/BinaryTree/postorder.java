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
public class postorder {
	static void post_order(Node root)
	{
		if(root==null)
		{
			return;
		}
		post_order(root.left);
		post_order(root.right);
		System.out.println(root.data+" ");
	}
	public static void main(String args[])
	{
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		System.out.println("Postorder:");
		post_order(root);
	}
}

