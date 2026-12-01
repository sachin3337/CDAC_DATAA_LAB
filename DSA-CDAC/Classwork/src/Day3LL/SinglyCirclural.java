package Day3LL;

import Day3LL.LinkedLiist.Node;

public class SinglyCirclural {
	static class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val = val;
			next = null;
		}
	}
	
	Node  head;
	Node tail;
	int size;
	
	SinglyCirclural(){
		head=null;
		tail = null;
		size = 0;
	}
	
	
	// Add at Head..
	public void addHead(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head = tail = newnode;
		}else {
			newnode.next = head;
			head = newnode;
			tail.next = head;			
		}
		size++;
	}
	
	
	public void addAtTail(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head=tail=newnode;
		}else {
			tail.next = newnode;
			tail = tail.next;
			tail.next = head;
		
		}
		size++;
	}
	
	
	public void addAtSpecific(int val, int idx) {
		Node newnode = new Node(val);
		if(head == null) {
			head =tail =  newnode;
		}else  if(size == 1) {
			addA
		}else if(idx<1){
			System.out.println("Invalid Index..");
			return;
		}
		
		
		
		if(size < idx) {
			System.out.println("Invalid Position..");
			return;
		}
		
		Node trav = head;
		for(int i =1 ; i< idx - 1; i++) {
			trav = trav.next;
		}
		
		newnode.next = trav.next;
		trav.next = newnode;
		size++;
	}
	
	
	public void deleteAtSpecific(int idx) {
		if(idx < 1) {
			System.out.println("Inavalid posi");
			return;
		}
		if(head == null) {
			System.out.println("LL is empty");
			return;
		}
		if(idx == 1) {
			head = head.next;
			tail = head;
			size--;
			return;
		}
		
		
		if(size < idx) {
			System.out.println("Invalid Position");
			return;
		}
		
		Node trav = head;
		while(trav.next.next != null) {
			trav = trav.next;
		}
		trav.next = trav.next.next;
	}
	
	
	// Display
	public void display() {
		if(head == null) {
			System.out.println("Linked List is Empty....");
			return;
		}else {
			Node temp = head;
			while(temp != null) {
				System.out.print(temp.val+"  ");
				temp = temp.next;
			}System.out.println();
		}
	}
	
	public void deleteAll() {
		head = null;
	}
	
	public static void main(String [] args) {
		LinkedLiist ll = new LinkedLiist();
		ll.addHead(10);
		ll.addHead(20);
		ll.addHead(30);
		ll.addHead(40);
		ll.addAtTail(50);
//		ll.deleteAtSpecific( 5 );
		
		ll.display();
//		ll.addAtTail(50);
//		ll.display();
//		ll.addAtSpecific(2, -1);
//		ll.display();
	}
	
}










