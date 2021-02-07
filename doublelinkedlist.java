public class doublelinkedlist
{
	class Node
	{
		int data;
		Node next;
		Node previous;
	public void Node(int data)
	{
		this.data=data;
	}
}
	public Node head=null;
	public Node tail=null;
	public void addNode(data)
	{
		Node newNode=new Node(data);
		if (head==null)
		{
			head=newNode;
			tail=newNode;
			head.next=null;	
			head.previous=null;
		}
		else
		{
			tail.next=newNode;
			newNode.next=tail;
			tail=newNode;
			tail.next=null;
		}
	}
	public void Display()
	{
		Node current= head;
		if(current==null)
		{
			System.out.println("EMpty");
		}
		while(current!=null)
		{
			System.out.println(current.data);
			current=current.next;
		}
	}
	public static void main (String args [])
	{
		doublelinkedlist l= new doublelinkedlist();
		l.addNode(32);
		l.Display();
	}
}