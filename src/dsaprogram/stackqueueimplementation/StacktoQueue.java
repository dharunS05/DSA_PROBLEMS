package dsaprogram.stackqueueimplementation;

import java.util.Stack;

public class StacktoQueue {
	Stack<String> s1 = new Stack<>();
	Stack<String> s2 = new Stack<>();
	
	void enqueue(String val) {
		while(!s1.isEmpty()) {
			s2.push(s1.pop());
		}
		
		s1.push(val);
		
		while(!s2.isEmpty()) {
			s1.push(s2.pop());
		}
	}
	
	void dequeue() {
		if(s1.isEmpty()) {
			System.out.println("The Is No Value Present in Stack");
		}
		System.out.println("Value Removed -> "+s1.pop());
	}
	
	void peek() {
		if(s1.isEmpty()) {
			System.out.println("The Is No Value Present in Stack");
		}
		System.out.println("Value Removed"+s1.peek());
	}
	
	void display() {
		System.out.println("====================================");
		for(String v:s1) {
			System.out.print(v+" ");
		}
		System.out.println("\n====================================");
	}
	
	public static void main(String[] args) {
		StacktoQueue q = new StacktoQueue();
		
		q.enqueue("a");
		q.enqueue("b");
		q.enqueue("c");
		q.enqueue("d");
		q.enqueue("e");
		
		q.display();
		
		q.dequeue();
		q.dequeue();
		
		q.display();
	}
}
