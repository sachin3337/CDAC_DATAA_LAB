package Day6;

public class PriorityQueue {
	Heap h ;
	PriorityQueue(int size){
		h = new Heap(size);
	}
	
	
	public void offer(int val) {
		if(h.isFull()) {
			System.out.println("Priority Queue Is full..");
		}else {
			h.add(val);
			System.out.println("Value Added...");
		}
	}
	
	
	public void poll() {
		if(h.isFull()) {
			System.out.println("Priority Queue Is full..");
		}else {
			h.delete();
			System.out.println("Value Deleted...");
		}
	}
	
}
