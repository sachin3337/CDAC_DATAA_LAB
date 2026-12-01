package Day3LL;

public class LinkedLiist {
	static class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val = val;
			next = null;
		}
	}
	
	Node  head;
	
	LinkedLiist(){
		head=null;
	}
	
	
	// Add at Head..
	public void addHead(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head = newnode;
		}else {
			newnode.next = head;
			head = newnode;
		}
	}
	
	
	public void addAtTail(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head=newnode;
		}else {
			Node temp = head;
			while(temp.next != null) {
				temp= temp.next;
			}
			temp.next = newnode;
		}
	}
	
	
	public void addAtSpecific(int val, int idx) {
		Node newnode = new Node(val);
		if(head == null) {
			head = newnode;
		}else  if(idx == 1) {
			newnode.next = head;
			head = newnode;
			return;
		}else if(idx<1){
			System.out.println("Invalid Index..");
			return;
		}
		
		int count = 0;
		Node trav = head;
		while(trav !=null) {
			count++;
			trav = trav.next;
		}
		
		if(count < idx) {
			System.out.println("Invalid Position..");
			return;
		}
		
		trav = head;
		for(int i =1 ; i< idx - 1; i++) {
			trav = trav.next;
		}
		
		newnode.next = trav.next;
		trav.next = newnode;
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
			return;
		}
		
		int  count = 0;
		Node trav = head;
		while(trav != null) {
			count++;
			trav = trav.next;
		}
		
		if(count < idx) {
			System.out.println("Invalid Position");
			return;
		}
		
		trav = head;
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
		ll.deleteAtSpecific( 5 );
		
		ll.display();
		ll.addAtTail(50);
		ll.display();
		ll.addAtSpecific(2, -1);
		ll.display();
	}
	
}










