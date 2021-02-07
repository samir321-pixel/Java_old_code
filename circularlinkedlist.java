public class circularlinkedlist
{
	class Node
	{
		int data;
		Node next;
	public Node(int data)
	{
		this.data=data;
	}
}
public Node head= null;
public Node tail= null;
	public void addNode(int data)
	{
		Node newNode=new Node(data);
		if(head==null)
		{
			head=newNode;
			tail=newNode;
			newNode.next=head;
		}
		else
		{
			tail.next=newNode;
			tail=newNode;
			tail.next=head;
		}
	}
	public void Display()
	{
		Node current=head;
		if(current==null)
		{
			System.out.println("empty");
		}
		else
		{
			System.out.println("list is ");
			do
			{
				System.out.print(current.data+ " ");
				current=current.next;
			}
			while(current!=head);
			{
				System.out.println();
			}
		}
	}
		public int getCount()
	{
		Node temp=head;
		int count=0;
		while(temp!=null)
		{
			count++;
			temp=temp.next;
		}
		System.out.println(count);
	}
	public static void main (String args [])
	{
		circularlinkedlist l= new circularlinkedlist();
		l.addNode(12);
		l.addNode(56);
		l.addNode(2);
		l.addNode(11);
		l.Display();
		System.out.println("size is" +l.getCount());
	}
}
			