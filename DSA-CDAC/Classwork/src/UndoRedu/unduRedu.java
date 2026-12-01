package UndoRedu;

import java.util.Scanner;
import java.util.Stack;

class LinkedList{
	class Node{
		private Node next;
		private int val;
		
		public Node(int val) {
			this.val = val;
			next = null;
		}
	}
	
	private Node head;
	public LinkedList() {
		head=null;
	}
	
	public boolean isEmpty(){
		return head == null;
	}
	
	public void addHead(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head= newnode;
		}else {
			newnode.next = head;
			head= newnode;
		}
	}
	
	
	
	public void addtail(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head= newnode;
		}else {
			Node trav = head;
			while(trav.next!=null) {
				trav = trav.next;
			}
			trav.next = newnode;
		}
	}
	
	public int deletebeg() {
		
		if(head == null) {
			System.out.println("Linked List is empty");
		}else {
			int val = head.val;
			head = head.next;
			System.out.println("Deleted..");
			return val;
		}
		return -1;
	}
	
	public int deletelast() {
		if(head == null) {
			System.out.println("Linked List is Emty..");
		}else if(head.next == null){
			head = null;
			System.out.println("deleted");
		}else {
			int val = 0;
			Node trav = head;
			while(trav.next.next!=null) {
				val = trav.next.val;
				trav = trav.next;
			}
			trav.next = null;
			System.out.println("deleted");
			return val;
		}
		return -1;
	}
	
	
	public void display() {
		Node trav = head;
		while(trav!=null) {
			System.out.print(" "+trav.val);
			trav = trav.next;
		}
	}
}

class Pair{
	String op;
	int data;
	
	Pair(String op, int data){
		this.data= data;
		this.op = op;
	}
}
public class unduRedu {

	static LinkedList ll = new LinkedList();
	static Scanner sc = new Scanner(System.in);
	static Stack<Pair> undo = new Stack<>();
	static Stack<Pair> redu = new Stack<>();
	
	public void pushUndo(Pair p) {
		if(undo.size()==5) {
		undo.remove(0);
		}
		undo.add(p);
	}
	
	public void exicuteOp(int choice, int data ) {
		switch(choice){
			
			case 1: 
				ll.addHead(data);
				pushUndo(new Pair("insertbeg",data));
				break;
				
			case 2: 
				ll.addtail(data);
				pushUndo(new Pair("insertlast",data));
				break;
				
			case 3: 
				int v = ll.deletebeg();
				pushUndo(new Pair("deletebeg",v));
				break;
				
			case 4: 
				int v1 = ll.deletelast();
				pushUndo(new Pair("deletelast", v1));
				break;
					
		}
	}
	
	
	public void undo() {
		if(undo.isEmpty()) {
			System.out.println("stack is empty");
			return;
		}
		
		Pair p = undo.pop();
		
		switch(p.op) {
		case "insertbeg":
			ll.deletebeg();
			break;
			
		case "insertlast":
			ll.deletelast();
			break;
			
		case "deletebeg":
			ll.addHead(p.data);
			break;
			
		case "deletelast":
			ll.addtail(p.data);
			break;
		}
		
		redu.add(p);
	}
	
	
	
	public void redu() {
		if(redu.isEmpty()) {
			System.out.println("stack is empty");
			return;
		}
		
		Pair p = redu.pop();
		
		switch(p.op) {
		case "insertbeg":
			ll.addHead(p.data);
			break;
			
		case "insertlast":
			ll.addtail(p.data);
			break;
			
		case "deletebeg":
			ll.deletebeg();
			break;
			
		case "deletelast":
			ll.deletelast();
			break;
		}
		
		undo.add(p);
	}
	
	
	public static void main(String [] args) {
		unduRedu ur = new unduRedu();
		int ch ;
		do {
			 System.out.println("\n--- LINKED LIST OPERATIONS ---");
	            System.out.println("1. Insert at Beginning");
	            System.out.println("2. Insert at End");
	            System.out.println("3. Delete from Beginning");
	            System.out.println("4. Delete from End");
	            System.out.println("5. Display List");
	            System.out.println("6. Undo");
	            System.out.println("7. Redo");
	            System.out.println("0. Exit");
	            System.out.print("Enter choice (1-8): ");
	            ch = sc.nextInt();
	            switch(ch) {
	            case 1:	
	            case 2:
	            	System.out.println("Enter val to insert : ");
	            	int n1 = sc.nextInt();
	            	ur.exicuteOp(ch, n1);
	            	break;
	            	
	            case 3:
	            case 4: 
	            	ur.exicuteOp(ch, 0);
	            	break;
	            	
	            case 5:
	            	ll.display();
	            	break;
	            	
	            case 6:
	            	ur.undo();
	            	break;
	            	
	            case 7:
	            	ur.redu();
	            	break;
	            }
		}while(ch!=0);
	}
}










