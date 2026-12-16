package dsaprogram.linkedlist;



class Node{
	Object data;
	Node next;
}

class SLL{
	Node head;
	Node tail;
	int size;
	
	//creation
	public void create(int val) {
		Node n = new Node();
		n.data = val;
		n.next = null;
		
		head = tail = n;
	}
	
	public void insert(int loc,int val) {
		if(head == null) {
			create(val);
			size++;
			return;
		}
		
		Node n = new Node();
		n.data = val;
		
		if(loc == 0) {
			n.next = head;
			head = n;
		}
		
		else if(loc >= size) {
			n.next = null;
			tail = tail.next = n;
		}
		else {
		Node temp = head;
		for(int i = 0; i<loc;i++) {
			temp = temp.next;
		}
		n.next = temp.next;
		temp.next = n;
		}
		size++;
		System.out.println("Size is :"+size);
	}
	
	//traversal
	public void traverse() {
		Node temp = head;
		System.out.print("Head -> ");
		while(temp != null) {
			System.out.print(temp.data+" -> ");
			temp =  temp.next;
		}
		System.out.print("tail");
		
		System.out.println("\n\n\n\n");
	}
	
	
	public void delete(int loc) {
		if(head == null) {
			System.out.println("The Linked List is Empty");
			return;
		}
		
		if(head == tail) {
			head = tail = null;
			size = 0;
			System.out.println("size" +size);
			return;
		}
		
		if(loc == 0) {
			head = head.next;
			size--;
			System.out.println("size" +size);
			return;
		}
		if(loc == size) {
			Node t = head;
			while(t.next != tail) {
				t = t.next;
			}
			t.next = null;
			tail = t;
			size--;
			System.out.println("size" +size);
			return;
		}
		Node t = head;
		for(int i = 0 ; i<loc;i++) {
			t = t.next;
		}
		t.next = t.next.next;
		size--;
		
		System.out.println("size" +size);
	}
	
	public void findMid() {
		Node slow = head,fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		
		System.out.println("The Mid Value is : "+slow.data);
	}
	
	public void reverseLL() {
		Node prev = null,next = null, curr = head;
		tail = head;
		
		while(curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		head = prev;
		traverse();
	}
}
public class MainClass {
	public static void main(String[] args) {
		SLL sll = new SLL();
//		sll.create(20);
//		sll.traverse();
		sll.insert(0, 10);
		sll.insert(1, 20);
		sll.insert(2, 30);
		sll.insert(3, 40);
		sll.insert(4, 50);
		sll.insert(5, 60);
		sll.insert(6, 70);
//		sll.delete();
		sll.traverse();
		sll.findMid();
		sll.traverse();
		sll.reverseLL();
//		sll.delete(0);
//		sll.delete(4);
//		sll.delete(0);
//		sll.delete(2);
//		sll.traverse();
	}
	
}
