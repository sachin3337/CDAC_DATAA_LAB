package BrowserHistory;

import java.util.Scanner;

//
//class Node {
//    String url;
//    Node prev;
//    Node next;
//
//    Node(String url) {
//        this.url = url;
//        prev = null;
//        next = null;
//    }
//}

public class BrowserHistory {

    static Node head = null;
    static Node current = null;

    // 1. Visit a new webpage
    static void visit(String url) {
        Node newNode = new Node(url);

        if (head == null) {
            head = newNode;
            current = newNode;
        } else {
            // Remove forward history
            current.next = null;

            // Connect the new webpage
            newNode.prev = current;
            current.next = newNode;

            current = newNode;
        }

        System.out.println("Visited: " + url);
    }
    
    

    // 2. Move to the previous webpage
    static void previous() {
        if (current == null || current.prev == null) {
            System.out.println("No previous webpage.");
            return;
        }

        current = current.prev;
        System.out.println("Current webpage: " + current.url);
    }

    // 3. Move to the next webpage
    static void next() {
        if (current == null || current.next == null) {
            System.out.println("No next webpage.");
            return;
        }

        current = current.next;
        System.out.println("Current webpage: " + current.url);
    }

    // 4. Display current webpage
    static void displayCurrent() {
        if (current == null) {
            System.out.println("Browser history is empty.");
        } else {
            System.out.println("Current webpage: " + current.url);
        }
    }

    // 5. Display all visited webpages
    static void displayHistory() {
        if (head == null) {
            System.out.println("Browser history is empty.");
            return;
        }

        Node temp = head;

        System.out.println("\nBrowser History:");

        while (temp != null) {
            if (temp == current) {
                System.out.print(" -> [" + temp.url + "] (Current)");
            } else {
                System.out.print(" -> " + temp.url);
            }

            temp = temp.next;
        }

        System.out.println();
    }

    // 6. Clear browser history
    static void clearHistory() {
        head = null;
        current = null;

        System.out.println("Browser history cleared.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Browser History =====");
            System.out.println("1. Visit New Webpage");
            System.out.println("2. Previous Webpage");
            System.out.println("3. Next Webpage");
            System.out.println("4. Display Current Webpage");
            System.out.println("5. Display All History");
            System.out.println("6. Clear History");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter webpage URL: ");
                    String url = sc.next();
                    visit(url);
                    break;

                case 2:
                    previous();
                    break;

                case 3:
                    next();
                    break;

                case 4:
                    displayCurrent();
                    break;

                case 5:
                    displayHistory();
                    break;

                case 6:
                    clearHistory();
                    break;

                case 7:
                    System.out.println("Exiting browser...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}