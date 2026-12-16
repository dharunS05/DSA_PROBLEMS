package dsaprogram.queue;

import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedQueue;

record Order(int id,String order,int quantity) {}

class OrderItem{
	private Queue<Order> item;
	
	public OrderItem() {
		item = new ConcurrentLinkedQueue<>();
	}
	//Set Order 
	public void addOrder(int id,String order,int quantity) {
		Order o = new Order(id, order, quantity);
		item.add(o);
	}
	
	public void displayOrder() {
		 System.out.println("\n+--------------------------------------------------+");
	        System.out.println("|            CURRENT BARISTA ORDER QUEUE           |");
	        System.out.println("+----------+------------------------+--------------+");
	        System.out.printf("| %-8s | %-22s | %-12s |%n", "TOKEN ID", "ITEM NAME", "QUANTITY");
	        System.out.println("+----------+------------------------+--------------+");

	        if (item.isEmpty()) {
	            System.out.printf("| %-48s |%n", "No active orders in queue.");
	        } else {
	            int position = 1;
	            for (Order ticket : item) {
	                String label = (position == 1) ? ticket.id() + " (NEXT)" : String.valueOf(ticket.id());
	                System.out.printf("| %-8s | %-22s | %-12d |%n",
	                        label, ticket.order(), ticket.quantity());
	                position++;
	            }
	        }
	        System.out.println("+----------+------------------------+--------------+\n");
	    
	}
	
	public void removeOrder() {
		if(item.isEmpty()) {
			System.out.println("The Order is Already Empty");
		}
		else {
			Order served = item.remove();
			System.out.printf(" [✓] Order Served  -> Token #%d: %s (Qty: %d) removed from queue.%n",
	                served.id(), served.order(), served.quantity());
		}
	}
}	

public class CoffeeShop {
	public static void main(String[] args) {
		 // --- Interactive CLI Menu for live testing --

		  System.out.println("====================================================");
	        System.out.println("         JAVA BREW COFFEE SHOP - ORDER SYSTEM       ");
	        System.out.println("====================================================");
	        
		OrderItem order = new OrderItem();
        Scanner scanner = new Scanner(System.in);
        int nextOrderId = 0;
        boolean running = true;

        while (running) {
        	
        	
            System.out.println("---------------- BARISTA CLI MENU ------------------");
            System.out.println(" 1. Add New Order (Enqueue)");
            System.out.println(" 2. Serve Next Order (Dequeue / Remove)");
            System.out.println(" 3. View Pending Orders Queue");
            System.out.println(" 4. Exit");
            System.out.print("Select an option (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter Item Name (e.g., Espresso, Latte): ");
                    String item = scanner.nextLine().trim();
                    System.out.print("Enter Quantity: ");
                    try {
                        int qty = Integer.parseInt(scanner.nextLine().trim());
                        order.addOrder(nextOrderId++, item, qty);
                    } catch (IllegalArgumentException e) {
                        System.out.println(" [!] Invalid quantity. Please enter a positive number.");
                    }
                }
                case "2" -> order.removeOrder();
                case "3" -> order.displayOrder();
                case "4" -> {
                    System.out.println("Closing Coffee Shop POS. Have a great day!");
                    running = false;
                }
                default -> System.out.println(" [!] Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    
		
	}
}
