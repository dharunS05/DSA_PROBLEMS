package dsaprogram.queue;

import java.util.Scanner;

public class QueueOperation {
	Object[] queue;
	int top,beg;
	
	public QueueOperation(int size) {
		queue = new Object[size];
		top = beg = -1;
	}
	
	//isfull condition
	public boolean isFull() {
		return top == queue.length-1;
	}
	
	//isEmpty condition
	public boolean isEmpty() {
		return (top == -1) || (beg == queue.length-1);
	}
	
	//Insertion 
	public void enQueue(Object val) {
		if(isFull()) {
			System.out.println("The Queue is Full...");
		}
		else if(beg == -1){
			beg++;
			queue[++top] = val;
			System.out.println("Value "+val+"Added in Queue");
		}
		else {
			queue[++top] =  val;
			System.out.println("Value "+val+"Added in Queue");
		}
	}
	
	// remove
	public void deQueue() {
		if(isEmpty()) {
			System.out.println("Queue is Empty....");
		}
		else {
			Object val = queue[beg];
			beg++;
		}
		
		if(beg > top) {
			beg = top = -1;
		}
	}
	
	//Display the First element or peek
	public void peek() {
		if(isEmpty()) {
			System.out.println("The Queue is Empty....");
		}
		else {
			System.out.println("The First Element in Queue is -> "+queue[beg]);
		}
	}
	
	public void Delete() {
		queue = null;
		top = beg = -1;
	}
	
	public static void main(String[] args) {
		int choice = 0;
		Scanner scanner = new Scanner(System.in);
		QueueOperation q = new QueueOperation(5);
		
		while (choice != 7) {
            // Print the dynamic CLI UI
            System.out.print("""
                    
                    ===============================================

                    |                    Queue                    |
                    ===============================================
                    1.Enqueue
                    2.Dequeue
                    3.Peek
                    4.Check Empty
                    5.Check Full
                    6.Delete
                    7.Exit
                    ===============================================
                    Choose Your Choice ? -> """);

            // Validate integer input to prevent crashes
            if (!scanner.hasNextInt()) {
                System.out.println("\n[!] Invalid input. Please enter a number between 1 and 7.");
                scanner.next(); // Clear invalid token
                continue;
            }

            choice = scanner.nextInt();
            System.out.println("-----------------------------------------------");

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter value to Enqueue: ");
                    if (scanner.hasNextInt()) {
                        int val = scanner.nextInt();
                        q.enQueue(val);
                    } else {
                        System.out.println("[!] Please enter a valid integer.");
                        scanner.next();
                    }
                }
                case 2 -> q.deQueue();
                case 3 -> q.peek();
                case 4 -> System.out.println(q.isEmpty() ? "Queue is EMPTY." : "Queue is NOT empty.");
                case 5 -> System.out.println(q.isFull() ? "Queue is FULL." : "Queue is NOT full.");
                case 6 -> q.Delete();
                case 7 -> System.out.println("Exiting program. Goodbye!");
                default -> System.out.println("[!] Invalid choice. Please select 1 to 7.");
            }
          
        }
        scanner.close();
    }
}
