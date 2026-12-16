package dsaprogram.circularLinkedList;


class Node{
	int data;
	Node next;
}

class CLL{
	Node head;
	Node tail;
	int size;
	
	//Creation
	public void create(int v) {
		Node n = new Node();
		n.data= v;
		n.next = n;
		head = tail = n;
		size = 1;
	}
	
	public void insert(int loc, int v) {
		if(head == null) {
			create(v);
			return;
		}
		
		Node n = new Node();
		n.data = v;
		
		if(loc == 0) {
			n.next = head;
			head = n;
			tail.next = head;
		}
		
		else if(loc >= size) {
			n.next = head;
			tail = tail.next = n;
		}
		else {
		Node t = head;
		
		for(int i=0;i<loc;i++) {
			t = t.next;
		}
		n.next = t.next;
		t.next = n;
		}
		size++;
	}
	
	public void traverse() {
		if(head == null) {
			System.out.println("No Value Present in List");
		}
		Node t = head;
		System.out.print("Head ->");
		do {
			System.out.print(t.data+" ->");
			t = t.next;
		}while(t != head);
		
		System.out.print("Tail -> Head");
	}
}
public class Main {
	
	public static void main(String[] args) {
		CLL cll = new CLL();
		cll.insert(0, 10);
		cll.insert(1, 20);
		
		cll.insert(3,40);
		cll.insert(1, 30);
		cll.traverse();
	}
}
