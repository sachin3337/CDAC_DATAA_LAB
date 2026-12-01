package BrowserHistory;

import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    static String text = "";

    static Stack<String> undoStack = new Stack<>();
    static Stack<String> redoStack = new Stack<>();

    // Insert text at the end
    static void insert(String str) {
        undoStack.push(text);
        redoStack.clear();

        text = text + str;

        System.out.println("Text inserted.");
    }

    // Delete the last character
    static void delete() {
        if (text.isEmpty()) {
            System.out.println("Text is empty.");
            return;
        }

        undoStack.push(text);
        redoStack.clear();

        text = text.substring(0, text.length() - 1);

        System.out.println("Last character deleted.");
    }

    // Undo last operation
    static void undo() {
        if (undoStack.empty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        redoStack.push(text);
        text = undoStack.pop();

        System.out.println("Undo successful.");
    }

    // Redo last undone operation
    static void redo() {
        if (redoStack.empty()) {
            System.out.println("Nothing to redo.");
            return;
        }

        undoStack.push(text);
        text = redoStack.pop();

        System.out.println("Redo successful.");
    }

    // Display text
    static void display() {
        System.out.println("Current text: " + text);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Text Editor ---");
            System.out.println("1. Insert Text");
            System.out.println("2. Delete Last Character");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. Display Text");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    String str = sc.nextLine();
                    insert(str);
                    break;

                case 2:
                    delete();
                    break;

                case 3:
                    undo();
                    break;

                case 4:
                    redo();
                    break;

                case 5:
                    display();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}