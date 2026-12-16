package dsaprogram.stackrealtimeproject;

import java.util.List;
import java.util.Scanner;
import java.util.Stack;




public class CodeEditor {
	private Stack<String> undo;
	private Stack<String> redo;
	private String currentMsg;
	
	public CodeEditor() {
		undo = new Stack<>();
		redo = new Stack<>();
		currentMsg = "";
	}
	
	public void edit(String msg) {
		undo.push(currentMsg);
		currentMsg = msg;
		redo.clear();  // everytime new msg add the previous future no longer exists... so we remove redo
		System.out.println("Content Added...");
	}
	
	public void undoText() {
		if(undo.isEmpty()) {
			System.out.println("There is No Previous Interaction Avaliable....");
		}
		else {
			// first update the redo
			redo.push(currentMsg);
			currentMsg = undo.pop();
			System.out.println("The Previous Content - "+currentMsg);
		}
	}
	
	public void redoText() {
		if(redo.isEmpty()) {
			System.out.println("There is No Future Action Avaliable....");
		}
		else {
			undo.push(currentMsg);
			currentMsg = redo.pop();
			System.out.println("The Future Interaction is - "+currentMsg);
		}
	}
	
	public void getCurrentMsg() {
		System.out.println("The Current Message - "+currentMsg);
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        CodeEditor ce = new CodeEditor();
        int choice = 0;

        System.out.println("==========================================");
        System.out.println("      WELCOME TO JAVA CLI CODE EDITOR     ");
        System.out.println("==========================================");

        while (choice != 6) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Edit / Add New Text");
            System.out.println("2. Undo Text");
            System.out.println("3. Redo Text");
            System.out.println("4. View Current Message");
            System.out.println("5. Run Preset Demo (Your Sample Sequence)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Enter new text: ");
                    String input = scanner.nextLine();
                    ce.edit(input);
                    break;
                case 2:
                    ce.undoText();
                    break;
                case 3:
                    ce.redoText();
                    break;
                case 4:
                    ce.getCurrentMsg();
                    break;
                case 5:
                    runPresetDemo();
                    break;
                case 6:
                    System.out.println("Exiting Code Editor. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select between 1 and 6.");
            }
        }
        scanner.close();
    }

    // Executes the exact sequence provided in your prompt
    private static void runPresetDemo() {
        System.out.println("--- RUNNING PRESET DEMO ---");
        CodeEditor ce = new CodeEditor();
        ce.edit("Hello");
        ce.edit("Welcome to The Another One of the Stack Program...");
        ce.edit("Thank You For Practicing Another one day...");
        ce.getCurrentMsg();
        ce.undoText();
        ce.undoText();
        ce.getCurrentMsg();
        ce.redoText();
        ce.getCurrentMsg();
        System.out.println("--- DEMO COMPLETE ---");
    }

	
	
	
}
