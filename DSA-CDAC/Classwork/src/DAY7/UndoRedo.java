package DAY7;

import java.util.LinkedList;
import java.util.*;
public class UndoRedo {

	// 5. Main Class containing Driver Menu]
	    public static void main(String[] args) {
	        ListManager manager = new ListManager();
	        Scanner scanner = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n--- LINKED LIST OPERATIONS ---");
	            System.out.println("1. Insert at Beginning");
	            System.out.println("2. Insert at End");
	            System.out.println("3. Delete from Beginning");
	            System.out.println("4. Delete from End");
	            System.out.println("5. Display List");
	            System.out.println("6. Undo");
	            System.out.println("7. Redo");
	            System.out.println("8. Exit");
	            System.out.print("Enter choice (1-8): ");

	            int choice;
	            try {
	                choice = Integer.parseInt(scanner.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("Please enter a valid number.");
	                continue;
	            }

	            if (choice == 1 || choice == 2) {
	                System.out.print("Enter value: ");
	                String data = scanner.nextLine();
	                manager.executeOperation(choice, data);
	            } else if (choice == 3 || choice == 4) {
	                manager.executeOperation(choice, null);
	            } else if (choice == 5) {
	                manager.displayList();
	            } else if (choice == 6) {
	                manager.undo();
	            } else if (choice == 7) {
	                manager.redo();
	            } else if (choice == 8) {
	                System.out.println("Exiting Application. Goodbye!");
	                break;
	            } else {
	                System.out.println("Invalid input choice. Select 1-8.");
	            }
	        }
	        scanner.close();
	}

}



// 1. Representing a single node in the Linked List
class Node {
    String data;
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

// 2. Standard Custom Singly Linked List Implementation
class CustomLinkedList {
    Node head;

    public void insertAtBeginning(String data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public String removeFromBeginning() { //imp
        if (head == null) return null;
        String removedData = head.data;
        head = head.next;
        return removedData;
    }

    public void insertAtEnd(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public String removeFromEnd() {
        if (head == null) return null;
        if (head.next == null) {
            String removedData = head.data; // imp
            head = null;
            return removedData;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        String removedData = temp.next.data;
        temp.next = null;
        return removedData;
    }

    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        System.out.print("Linked List: ");
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " -> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }
}

// 3. Command class to encapsulate transactions for Undo/Redo operations
class Command {
    String action; // "insert_beg", "insert_end", "delete_beg", "delete_end"
    String data;

    public Command(String action, String data) {
        this.action = action;
        this.data = data;
    }
}

// 4. History Manager holding list state, undo stack, and redo stack
class ListManager {
    private final CustomLinkedList ll = new CustomLinkedList();
    private final LinkedList<Command> undoStack = new LinkedList<>();
    private final LinkedList<Command> redoStack = new LinkedList<>();
    private final int MAX_HISTORY = 5; // Cap history to optimize memory

    private void pushUndo(Command cmd) {
        if (undoStack.size() >= MAX_HISTORY) {
            undoStack.removeFirst(); // Discard the oldest operation
        }
        undoStack.addLast(cmd);
    }

    public void executeOperation(int choice, String data) {
        // Any new action clears the redo history chain
        redoStack.clear();

        switch (choice) {
            case 1: // Insert at Beginning
                ll.insertAtBeginning(data);
                pushUndo(new Command("insert_beg", data));
                System.out.println("Inserted \"" + data + "\" at the beginning.");
                break;
            case 2: // Insert at End
                ll.insertAtEnd(data);
                pushUndo(new Command("insert_end", data));
                System.out.println("Inserted \"" + data + "\" at the end.");
                break;
            case 3: // Delete from Beginning
                String remBeg = ll.removeFromBeginning();
                if (remBeg != null) {
                    pushUndo(new Command("delete_beg", remBeg));
                    System.out.println("Deleted \"" + remBeg + "\" from the beginning.");
                } else {
                    System.out.println("List is empty. Nothing to delete.");
                }
                break;
            case 4: // Delete from End
                String remEnd = ll.removeFromEnd();
                if (remEnd != null) {
                    pushUndo(new Command("delete_end", remEnd));
                    System.out.println("Deleted \"" + remEnd + "\" from the end.");
                } else {
                    System.out.println("List is empty. Nothing to delete.");
                }
                break;
        }
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        Command cmd = undoStack.removeLast();

        // Perform the inverse action to roll back changes
        switch (cmd.action) {
            case "insert_beg":
                ll.removeFromBeginning();
                break;
            case "insert_end":
                ll.removeFromEnd();
                break;
            case "delete_beg":
                ll.insertAtBeginning(cmd.data);
                break;
            case "delete_end":
                ll.insertAtEnd(cmd.data);
                break;
        }

        redoStack.addLast(cmd);
        System.out.println("Undo successful: Rolled back '" + cmd.action + "' [" + cmd.data + "]");
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return;
        }

        Command cmd = redoStack.removeLast();

        // Re-apply original action
        switch (cmd.action) {
            case "insert_beg":
                ll.insertAtBeginning(cmd.data);
                break;
            case "insert_end":
                ll.insertAtEnd(cmd.data);
                break;
            case "delete_beg":
                ll.removeFromBeginning();
                break;
            case "delete_end":
                ll.removeFromEnd();
                break;
        }

        undoStack.addLast(cmd);
        System.out.println("Redo successful: Re-applied '" + cmd.action + "' [" + cmd.data + "]");
    }

    public void displayList() {
        ll.display();
    }
}
