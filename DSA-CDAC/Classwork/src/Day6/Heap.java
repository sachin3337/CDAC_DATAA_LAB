package Day6;

public class Heap {
	int [] arr ;
	int size;
	
	Heap(int size){
		arr = new int[size+1];
		size = 0;
	}
	
	public boolean isFull() {
		return size == arr.length;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	public void add(int val) {
		size++;
		arr[size] = val;
		int ci = size;
		int pi = ci/2;
		
		while(pi>=1) {
			if(arr[pi]<arr[ci]) break;
			
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			
			ci = pi;
			pi = ci/2;
		}
	}
	
	
	public int delete() {
		int min = arr[1];
		arr[1] = arr[size];
		size--;
		
		int pi = 1;
		int ci = pi*2;
		
		while(ci<=size) {
			if((ci + 1 <= size) && arr[ci + 1]<arr[ci]) ci = ci +1;
			
			if(arr[pi]<arr[ci]) break;
			
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			
			pi = ci;
			ci = pi*2;
		}
		
		return min;
	}
	
	public void display() {
		System.out.println();
		for(int i = 1; i<=size; i++) {
			System.out.print(" "+arr[i]);
		}
	}
	public static void main(String [] args) {
		Heap h = new Heap(5);
		h.add(10);
		h.add(20);
		h.add(1);
		h.add(4);
		h.add(5);
		h.display();
		h.delete();
		h.display();
		h.delete();
		h.display();
		h.delete();
		h.display();
		h.delete();
		h.display();
	}
}
