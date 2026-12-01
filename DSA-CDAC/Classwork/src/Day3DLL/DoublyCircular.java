package Day3DLL;

public class DoublyCircular {
	static class Node{
		private Node next;
		private Node prev;
		private int val;
		
		public Node(int val) {
			this.val = val;
			next = null;
			prev = null;
		}
	}
	
	private Node head;
	private int size;
	
	
	public void addAtFirst(int val) {
		Node newnode = new Node(val);
		
		if(head == null) {
			head = newnode;
			newnode.next = head;
			newnode.prev = head;
		}else {
			newnode.next = head;
			head.prev.next = newnode;
			newnode.prev = head.prev;
			head.prev =newnode;
			head = newnode;
			
		}
		size++;
	}
	
	public void addAtLastt(int val) {
		Node newnode = new Node(val);
		
		if(head == null) {
			head = newnode;
			newnode.next = head;
			newnode.prev = head;
		}else {
			newnode.next = head;
			head.prev.next = newnode;
			newnode.prev = head.prev;
			head.prev =newnode;
			
		}
		size++;
	}
	
	public void deleteAtPos(int idx) {
		if(idx<1 || idx > size) {
			System.out.println("Invalid index..");
			return;
		}
		if(head==null) {
			System.out.println("Empty..");
		}else if(idx == 1) {
			deleteAtFirst();
		}else {
			Node trav = head;
			for(int i = 1; i<idx-1; i++) trav = trav.next;
			
			trav.next = trav.next.next;
			trav.next.prev = trav;
			
		}
		size--;
	}
	
	public void deleteAtFirst() {
		if(head==null) {
			System.out.println("Empty..");
		}else if(head.next == head) {
			head = null;
		}else {
			head.prev.next = head.next;
			head.next.prev = head.prev;
			head = head.next;
		}
		size--;
	}
	
	
	public void deleteAtLast() {
		if(head==null) {
			System.out.println("Empty..");
		}else if(head.next == head) {
			head = null;
		}else {
			head.prev.prev.next = head;
			head.prev = head.prev.prev;
//			head = head.next;
		}
		size--;
	}
	
	

	
	public void display() {
		if(head == null) return;
		Node trav  =head;
		System.out.print("Data : ");
		do {
			System.out.print(trav.val+" ");
			trav = trav.next;
		}while(trav!=head);
		System.out.println();
	}
	
	
	
	public void displayrev() {
		if(head == null) return;
		Node trav  =head.prev;
		System.out.print("Rev Data : ");
		do {
			System.out.print(trav.val+" ");
			trav = trav.prev;
		}while(trav!=head.prev);
		System.out.println();
	}
	
	public static void main(String[] args) {
		DoublyCircular ll = new DoublyCircular();
//		ll.addAtFirst(30);
//		ll.addAtFirst(20);
//		ll.addAtFirst(10);
		ll.addAtLastt(10);
		ll.addAtLastt(20);
		ll.addAtLastt(30);
		ll.addAtLastt(40);
//		ll.deleteAtFirst();
//		ll.deleteAtLast();
		ll.deleteAtPos(5);
		ll.display();
		ll.displayrev();
	}
}
