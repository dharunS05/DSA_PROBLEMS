package dsaprogram.linkedlist;


class node1{
	int data;
	node1 next,prev;
}

class DLList{
	node1 head;
	node1 tail;
	int size;
	
	public void create(int v) {
		node1 n = new node1();
		n.data = v;
		head = tail = n;
		size = 1;
	}
	
	public void insert(int loc,int v) {
		if(head == null) {
			create(v);
			return;
		}
		
		node1 n = new node1();
		n.data = v;
		if(loc == 0) {
			n.next = head;
			head.prev = n;
			head = n;
		}
		else if(loc >= size) {
			n.next = null;
			n.prev = tail;
			tail = tail.next = n;
		}
		else {
			node1 t = head;
			for(int i=0;i<loc-1;i++) {
				t = t.next;
			}
			n.next = t.next;
			n.prev = t;
			t.next.prev = n;
			t.next = n;
		}
		size++;
		
		}
	
	public void traversal() {
		if(head == null) {
			System.out.println("No Data Present  ");
			return;
		}
		
		node1 t = head;
		System.out.print("Head -> <- ");
		while(t != null) {
			System.out.print(t.data+" -> <- ");
			t = t.next;
		}
		System.out.print("tail");
	}
	}

public class DoubleLL {
	public static void main(String[] args) {
		
	
	DLList dll = new DLList();
	dll.create(10);
	dll.insert(0, 5);
	dll.insert(2, 30);
	dll.insert(1, 20);
	dll.traversal();
	}
	
}
