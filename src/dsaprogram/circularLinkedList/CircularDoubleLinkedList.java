package dsaprogram.circularLinkedList;


class node1{
	node1 next,prev;
	int data;
}

class CDLL{
	node1 head,tail;
	int size;
	
	void create(int v) {
		node1 n = new node1();
		n.data = v;
		n.next = n.prev = n;
		head = tail = n;
		size = 1;
	}
	
	void insert(int loc, int v) {
		if(head == null) {
			create(v);
			return;
		}
		
		node1 n = new node1();
		n.data = v;
		
		if(loc == 0) {
			n.next = head.next;
			n.prev = tail;
			head = head.prev = n;
			tail.next = head;
		}
		
		else if(loc >= size) {
			n.next = head;
			n.prev = tail;
			tail = tail.next = n;
			head.prev = tail;
		}
		
		else {
			node1 t = head;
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
		node1 t = head;
		do {
			System.out.print(t.data+" -> <- ");
			t = t.next;
		}while(t != head);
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
			head.prev = tail;
			tail.next = head;
			size--;
			return;
		}
		
		else if(loc == size-1) {
			tail = tail.prev;
			tail.next = head;
			head.prev = tail;
			size--;
			return;
		}
		
		else {
			node1 t = head;
			for(int i=0;i<loc;i++) {
				t= t.next;
			}
			
			t.next.prev = t.prev;
			t.prev.next = t.next;
			size--;
			return;
		}
		
	}

	public void search(int v) {
		if(head == null) {
			System.out.println("No Value are Present");
			return;
		}
		
		node1 t = head;
		int i = 0;
		do {
			if(t.data == v) {
				System.out.println("Value Fount at Index "+i);
				return;
			}
			
			t = t.next;
			i++;
		}while(t != head);
	}
}
public class CircularDoubleLinkedList {
		public static void main(String[] args) {
			CDLL c = new CDLL();
			c.create(20);
			c.traversal();
			
			c.insert(0, 10);
			c.insert(2, 40);
			c.insert(2, 30);
			c.traversal();
			
//			c.delete(0);
//			c.delete(3);
			c.delete(2);
			c.traversal();
			
			System.out.println();
			c.search(20);
			
			
		}
}
