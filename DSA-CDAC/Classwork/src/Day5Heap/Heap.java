package Day5Heap;

public class Heap {
	private int [] arr;
	private int size;
	
	public Heap(int size) {
		this.size = 0;
		arr=new int[size];
	}
	
	public boolean isFull() {
		return size == arr.length-1;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	public int getMax() {
		return arr[1];
	}
	
	
	public void add(int val) {
		size++;
		arr[size] = val;
				
		int ci  =size;
		int pi = ci/2;
		
		while(pi>=1) {
			if(arr[pi]>arr[ci]) break;
			
			int temp = arr[pi];
			arr[pi] = arr[ci];
			arr[ci] = temp;
			
			ci = pi;
			pi = ci/2;
		}
		
	}
	
	
	public int delete(int val) {
		int max = arr[1];
		arr[1] = arr[size--];
		
				
		
		int pi = 1;
		int ci = pi*2;
		
		while(ci<= size) {
			if((ci+1)>size && arr[ci+1]>arr[ci]) {
				ci = ci+1;
			}
			
			if(arr[pi]>arr[ci]) break;
			
			int temp = arr[ci];
			arr[ci] = arr[pi];
			arr[pi] = temp;
			
			pi = ci;
			ci = 2*pi;
		}
		return max;
		
	}
	
	
	
	public static void main(String [] args) {
		Heap  h = new Heap(10);
		
		h.add(10);
		h.add(20);
		h.add(5);
		h.add(1);
		h.add(-1);
		h.add(8);
		h.add(9);
		h.add(15);
		
		int max = h.getMax();
		System.out.println("max : "+max);
		
		System.out.println("Deleted : "+h.delete(max));
		
		int max1 = h.getMax();
		System.out.println("max : "+max1);
		
	}
	
}
