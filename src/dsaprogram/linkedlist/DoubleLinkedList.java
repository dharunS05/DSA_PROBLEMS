package dsaprogram.linkedlist;

class node{
	int data;
	node prev,next;
}

class DLL{
	node head, tail;
	int size;
	
	void create(int v) {
		node n = new node();
		n.data = v;
		head = tail = n;
		size = 1;
	}
	
	void insert(int loc,int v) {
		if(head == null) {
			create(v);
			return;
		}
		
		node n = new node();
		n.data = v;
		
		if(loc == 0) {
			n.next = head;
			n.prev = null;
			head = head.prev = n;	
		}
		
		else if(loc >= size) {
			n.next = null;
			n.prev = tail;
			tail = tail.next = n;
		}
		else {
			node t = head;
			for(int i = 0; i< loc-1; i++) {
				t = t.next;
			}
			n.next = t.next;
			n.prev = t;
			t.next.prev = n;
			t.next = n;
		}
		size++;
	}
	
	void traversal() {
		if(head == null) {
			System.out.println("Value Not Present");
		}
		System.out.print("head -> <- ");
		node t = head;
		while(t != null) {
			System.out.print(t.data+" -> <- ");
			t = t.next;
		}
		System.out.print(" tail");
		System.out.println();
		
	}
	
	void delete(int loc) {
		
		if(head == null) {
			System.out.println("The List is Empty");
			return;
		}
		
		if(loc < 0 || loc>=size) {
			System.out.println("Size Error");
			return;
		}
		
		
		if(head == tail) {
			head = tail = null;
			size = 0;
			return;
		}
		
		if(loc == 0) {
			head = head.next;
			head.prev = null;
			size--;
			return;
		}
		
		else if(loc == size-1) {
			tail = tail.prev;
			tail.next = null;
			size--;
			return;
		}
		
		else {
			node t = head;
			for(int i=0;i<loc;i++) {
				t= t.next;
			}
			
			t.next.prev = t.prev;
			t.prev.next = t.next;
			size--;
			return;
		}
		
	}
	
	public void revTraversal() {
		node t = tail;
		if(tail == null) {
			System.out.println("Invalid");
			return;
		}
		System.out.print("tail -> <-");
		while(t != null) {
			System.out.print(t.data+" -> <-");
			t = t.prev;
		}
		System.out.print("head");
	}
	
	public void search(int v) {
		node t = head;
		int i=0;
		while(t != null) {
			if(t.data == v) {
				System.out.println("Value Found: "+t.data+" at index of "+i);
				return;
			}
			t = t.next;
			i++;
		}
	}
	
}

public class DoubleLinkedList {
	
	public static void main(String[] args) {
		DLL dll = new DLL();
		dll.create(20);
		
		
		dll.insert(0, 10);
		dll.insert(3,40);
		dll.insert(2, 30);
		dll.insert(4, 50);
		
		dll.traversal();
		
//		dll.delete(0);
		dll.delete(4);
//		dll.delete(0);
		dll.delete(2);
		dll.traversal();
		
		System.out.println();
		dll.revTraversal();
		System.out.println();
		dll.search(20);;
	}
}
