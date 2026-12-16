package dsaprogram.bookstack;

import java.util.Stack;

public class BookStackingSystem {
	private String bookName;
	private Stack<String> bookStack;
	
	public BookStackingSystem() {
		bookName = " ";
		bookStack = new Stack<>();
	}
	
	public void addBook(String bookName) {
		bookStack.push(bookName);
		this.bookName = bookName;
	}
	
	public void removebook() {
		bookStack.pop();
		System.out.println("The  Book is Removed...");
	}
	
	public void displayTopBook() {
		System.out.println("The TopMost Book is - "+bookStack.peek());
	}
	
	public static void main(String[] args) {
		BookStackingSystem bss = new BookStackingSystem();
		bss.addBook("Java Begineer Study");
		bss.addBook("Python  Advance Study");
		bss.addBook("Java Spring Boot Study Guide");
		
		bss.displayTopBook();
		
		bss.removebook();
		
		bss.displayTopBook();
	}
	
}
