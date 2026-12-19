package Queue;

public class queuelinkedlist {
	class node{
		int data;
		node next;
		node(int data)
		{
			this.data=data;
			this.next=null;
		}
	}
	node front=null;
	node rear=null;
	
	void enqueue(int value)
	{
		node newnode=new node(value);
		if(front==null)
		{
			front=newnode;
			rear=newnode;
		}
		else {
			rear.next=newnode;
			rear=newnode;
		}
	}
    int dequeue()
    {
    	if(front==null)
    	{
    		System.out.println("queue is empty");
    		return -1;
    	}
    	int data=front.data;
    	front=front.next;
    	if(front==null)
    	{
    		rear=null;
    	}
    	return data;
    }
    int peek()
    {
    	if(front==null)
    	{
    		return -1;
    	}
    	return front.data;
    }
    void display()
    {
    	node temp=front;
    	while(temp!=null)
    	{
    		System.out.println(temp.data);
    		temp=temp.next;
    	}
    }
    public static void main(String args[])
    {
    	queuelinkedlist qq = new queuelinkedlist();
    	qq.enqueue(10);
    	qq.enqueue(20);;
    	qq.enqueue(30);
    	System.out.println("queue elements");
    	qq.display();
    	System.out.println("deleted"+qq.dequeue());
    	System.out.println("after dequeue");
    	qq.display();
    }
}
