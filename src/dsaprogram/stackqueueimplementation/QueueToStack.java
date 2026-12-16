package dsaprogram.stackqueueimplementation;

import java.util.LinkedList;
import java.util.Queue;

public class QueueToStack {
	Queue<Integer> q1 = new LinkedList<>();
	Queue<Integer> q2 = new LinkedList<>();
	
	void push(int val) {
		while(!q1.isEmpty()) {
			q2.add(q1.poll());
		}
		
		q1.add(val);
		
		while(!q2.isEmpty()) {
			q1.add(q2.poll());
		}
		
	
		
	}
	
	void pop() {
		if(q1.isEmpty()) {
			System.out.println("The Is No Value Present in Stack");
		}
		System.out.println("Value Removed -> "+q1.poll());
	}
	
	void peek() {
		if(q1.isEmpty()) {
			System.out.println("The Is No Value Present in Stack");
		}
		System.out.println("Value Removed"+q1.peek());
	}
	
	void display() {
		System.out.println("====================================");
		for(int v:q1) {
			System.out.print(v+" ");
		}
		System.out.println("\n====================================");
	}
	
	public static void main(String[] args) {
	QueueToStack q = new QueueToStack();
	
	q.push(10);q.push(20);q.push(30);
	q.push(40);q.push(60);
	
	q.display();
	
	q.pop();
	q.pop();
	
	q.display();
	}
}
