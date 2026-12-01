package Day6;

public class SelectionSort {
	
	public static void selection(int [] arr) {
		int n = arr.length;
		for(int i = 0; i<n-1; i++) {
		int min = i;
			for(int j = i+1; j<n; j++) {
				if(arr[min]>arr[j]) {
					min = j;
				}
			}
			
			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
	}
	
	
	
	public static void bubble(int [] arr) {
		int n = arr.length;
		
		for(int i = 1; i<n; i++) {
			for(int j = 0; j<n-i; j++) {
				if(arr[j+1]<arr[j]) {
					int temp  = arr[j+1];
					arr[j+1] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	
	public static void bubbleOptimize(int [] arr) {
		int n = arr.length;
		int pass = 0;
		int swap = 0;
		boolean flag;
		for(int i = 1; i<n; i++) {
			++pass;
			flag = false;
			for(int j = 0; j<n-i; j++) {
				swap++;
				if(arr[j+1]<arr[j]) {
					int temp  = arr[j+1];
					arr[j+1] = arr[j];
					arr[j] = temp;
					flag = true;
				}
			}
			
			if(!flag) break;
		}
		
		System.out.println();
		System.out.println("Pass : "+pass);
		System.out.println("Swap : "+swap);
	}
	
	
	public static void InsertionSort(int [] arr) {
		int n = arr.length;
		int pass = 0;
		int swap = 0;
		boolean flag;
		for(int i = 1; i<n; i++) {
			pass++;
			int ele = arr[i];
			int j;
			flag = false;
			for( j = i-1;j>=0; j--) {
				swap++;
				if(arr[j]>=ele) {
					arr[j+1] = arr[j];
					flag = true;
				}else break;
			}
			arr[j+1] = ele;
		}

		System.out.println();
		System.out.println("Pass : "+pass);
		System.out.println("Swap : "+swap);
	}
	
	
	
	public static void mergeSort(int [] arr) {
		int n = arr.length;
		if(n==1) return;
		int [] a  = new int[n/2];
		int [] b = new int[n-n/2];
		
		int idx = 0;
		for(int i = 0;i<a.length; i++) a[i] = arr[idx++];
		for(int j = 0; j<b.length; j++) b[j] = arr[idx++];
		
		mergeSort(a);
		mergeSort(b);
		
		merge(a,b, arr);
		
	}
	
	
	public static void merge(int [] a, int[]b, int arr[]) {
		int i = 0;
		int j =0;
		int k = 0;
		
		while(i<a.length && j<b.length) {
			if(a[i]<b[j]) arr[k++]=a[i++];
			else arr[k++]  =b[j++];
		}
		
		while(i<a.length) arr[k++] = a[i++];
		while(j<b.length) arr[k++] = b[j++];
	}
	
	
	public static void quickSort(int [] arr,int left, int right) {
		if(left >= right) return;
		
		int i = left; 
		int j = right;
		
		while(i<j) {
			for(; i<=right && arr[i]<= arr[left]; i++ );
			
			for(;arr[j] > arr[left]; j-- );
			
			if(i<j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
			
		}
		
		int temp = arr[j];
		arr[j] = arr[left];
		arr[left] = temp;
		
		quickSort(arr, left, j-1);
		quickSort(arr, j+1, right);
	}
	
	
	
//	public static void 
	
	
	
	public static void main(String [] args) {
		int [] arr = {44, 11, 55, 22, 66, 33};
		
		System.out.print("Before Sorting : ");
		for(int ele : arr) {
			System.out.print(ele+ " ");
		}
		
//		selection(arr);
//		System.out.println();
//		System.out.print("Selection Sort : ");
//		for(int ele : arr) {
//			System.out.print(ele+ " ");
//		}
		
		
//		bubble(arr);
//		bubbleOptimize(arr);
//		System.out.println();
//		System.out.print("Bubble Sort : ");
//		for(int ele : arr) {
//			System.out.print(ele+ " ");
//		}
		
		
//		InsertionSort(arr);
//		System.out.println();
//		System.out.print("Insertion sort : ");
//		for(int ele : arr) {
//			System.out.print(ele+ " ");
//		}
//		
//		mergeSort(arr);
//		System.out.println();
//		System.out.print("Merge sort : ");
//		for(int ele : arr) {
//			System.out.print(ele+ " ");
//		}
		
		
		quickSort(arr,0,arr.length-1);
		System.out.println();
		System.out.print("Quick sort : ");
		for(int ele : arr) {
			System.out.print(ele+ " ");
		}
	}
}
