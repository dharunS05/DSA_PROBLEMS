package dsaprogram.arraytasks;

public class Stack {
	int[] stack;
	int top;
	
	//Stack Creation
	public Stack(int size) {
		stack = new int[size];
		top = -1;
	}
	
	//is empty
	public boolean isEmpty() {
		return top == -1;
	}
	
	// array full condition
	public boolean isFull() {
		return stack.length-1 == top;
	}
	
	//array Push Values:
	public void push(int val) {
		if(isFull()) {
			System.out.println("The Stack is Full So You Can't Add Value ... ");
		}
		else {
			stack[++top] = val;
			System.out.println("The Value :"+val+" Added in the Stack...");
		}
	}
	
	//pop Operation
	public void pop() {
		if(isEmpty()) {
			System.out.println("The Stack is Empty....");
		}
		else {
			int v = stack[top];
			top--;
			System.out.println("The Value "+v+" removed from Stack");
		}
	}
	
	//peek
	public void peek() {
		if(isEmpty()) System.out.println("Stack is Empty");
		
		else {
			System.out.println("The Peak value is "+stack[top]);
		}
	}
	
	//delete the whole stack
	public void delete() {
		stack = null;
		System.out.println("The Stack is Deleted....");
	}
	
	public static void main(String[] args) {
		Stack stack = new Stack(6);
		stack.peek();
		stack.isEmpty();
		stack.isFull();
		stack.push(10);stack.push(20);stack.push(30);
		stack.push(40);stack.push(50);stack.push(60);
		stack.peek();
		stack.pop();
		stack.peek();
		stack.pop();
		stack.delete();
		stack.peek();
	}
}
