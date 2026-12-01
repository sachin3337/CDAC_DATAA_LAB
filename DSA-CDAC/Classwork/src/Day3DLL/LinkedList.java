package Day3DLL;

public class LinkedList {
	static class Node{
		private int val;
		private Node next;
		private Node prev;
		
		public Node(int val) {
			this.val = val;
			next = prev =null;
		}
	}
	
	private int size;
	private Node head;
	private Node tail;
	
	public LinkedList() {
		size = 0;
		head = null;
		tail = null;
		
	}
	
	public void addfirst(int val) {
		Node newnode = new Node(val);
		if(head == null) {
			head = tail = newnode;
		}else {
			newnode.next = head;
			head.prev = newnode;
			head = newnode;
		}
		size++;	
	}
	
	
	public void addLast(int val) {
		Node newnode = new Node(val);
		if(tail == null) {
			head = tail = newnode;
		}
		else {
			newnode.prev = tail;
			tail.next = newnode;
			
			tail = newnode;
		}
		size++;	
	}
	
	
	public void addAtPos(int val, int idx) {
		Node newnode = new Node(val);
		if(idx<1 || idx>size+1) {
			System.out.println("Invalid Index....");
		}else if(head == null) {
			head=tail = newnode;
		}else if(idx == 1) {
			newnode.next=head;
			head.prev = newnode;
			head = newnode;
		}else if(idx == size+1) {
			tail.next = newnode;
			newnode.prev = tail;
			tail = newnode;
		}else {
			Node trav = head;
			for(int i = 1; i<idx-1; i++) {
				trav = trav.next;
			}
			newnode.next = trav.next;
			trav.next.prev = newnode;
			trav.next = newnode;
			newnode.prev = trav;
		}
		size++;
	}
	
	
	
	public void deleteFirst() {
		if(head==null) {
			System.out.println("already Empty.");
		}else if(head.next==null) {
			head = tail = null;
		}else {
			head = head.next;
			head.prev = null;
		}
		size--;
	}
	
	
	public void deleteLast() {
		if(head==null) {
			System.out.println("Already Empty.");
		}else if(head.next==null) {
			head = tail = null;
		}else {
			tail = tail.prev;
			tail.next = null;
		}
		size--;
	}
	
	
	public void deleteAtPos(int idx) {
		if(idx<1 || idx > size+1) return;
		if(head==null) {
			System.out.println("Already Empty.");
		}else if(head.next==null) {
			head = tail = null;
		}else if(idx == size+1){
			tail = tail.prev;
			tail.next = null;
		}else{
			Node trav = head;
			for(int i = 1; i<idx - 1 ;  i++) {
				trav = trav.next;
			}
			trav.next = trav.next.next;
			trav.next.prev = trav;
		}
		size--;
	}
	
	
	public void display() {
		if(head==null) {
			System.out.println("List is empty...");

		}else {
			System.out.print("fwd list is : ");
			Node trav = head;
			do {
				System.out.print( trav.val+" ");
				if(head.next==null) return;
				trav = trav.next;
			}while(trav!=null);
		}System.out.println();
		System.out.println("Size : "+size);
	}
	
	
	public void displayRev() {
		if(tail==null) {
			System.out.println("List is empty...");

		}else {
			System.out.print("Rev List is : ");
			Node trav = tail;
			do {
				System.out.print( trav.val+" ");
				if(tail.prev==null) return;
				trav = trav.prev;
			}while(trav!=null);
		}System.out.println();
		System.out.println("Size : "+size);
	}
	
	public boolean isEmpty() {
		return head == null;
	}
	
	public int size() {
		return size;
	}
	public void  deleteAll() {
		head=tail=null;
	}
	
	
	
	public static void main(String [] args) {
		LinkedList ll = new LinkedList();
		
		ll.addLast(10);
		ll.addLast(20);
		ll.addLast(30);
		ll.addLast(40);
		
		ll.deleteAtPos(0);
//		ll.deleteLast();
//		ll.deleteFirst();
//		ll.addAtPos(40, 4);
		ll.display();
//		ll.displayRev();
	}
}
