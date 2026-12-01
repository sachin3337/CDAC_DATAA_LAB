package DAY7;

public class Queue {
	private int [] arr;
	private int front , rear;
	private int size;
	
	public Queue(int size) {
		this.size = 0;
		arr = new int [size];
		front=rear = 0;
	}
	
	public boolean isEmpty() {
		return size == 0;
	}
	public boolean isFull() {
		return size==arr.length;
	}
	public void Offer(int val) {
		if(isFull()) {
			System.out.println("Queue is full..");
		}else {
			arr[rear] = val;
			rear++;
			size++;
		}
	}
	
	
	public int poll() {
		int res = -1;
		if(isEmpty()) {
			System.out.println("Queue is empty..");
		}else {
			res = arr[front];
			front++;
			size--;
			
		}
		return res;
		
	}
	
	public void display() {
		
		for(int i = front; i<rear; i++) {
			System.out.print(" " + arr[i]);
		}
		System.out.println();
	}
	
	
	public static void main(String [] args) {
		Queue q = new Queue(3);
		q.Offer(10);
		q.Offer(20);
		q.Offer(30);
		q.display();
		System.out.println(q.poll());
		q.display();
	}
}
