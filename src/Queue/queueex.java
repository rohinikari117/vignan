package Queue;

public class queueex {
int arr[]=new int[5];
int r=-1;
int f=0;
void enqueue(int value) {
	if(r==arr.length-1)
	{
		System.out.println("queue overflow");
		return;
	}
	r++;
	arr[r]=value;
}
int dequeue()
{
	if(f>r)
	{
		System.out.println("queue underflow");
		return -1;
	}
	int data=arr[f];
	f++;
	return data;
}
void display()
{
	if(f>r)
	{
		System.out.println("queue is empty");
		return;
	}
	for(int i=f;i<=r;i++)
	{
		System.out.println(arr[i]);
	}
}
public static void main(String args[]) {
	queueex qq=new queueex();
	qq.enqueue(10);
	qq.enqueue(20);
	qq.enqueue(30);
	qq.dequeue();
	qq.display();
}
}
