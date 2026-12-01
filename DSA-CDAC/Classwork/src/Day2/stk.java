package Day2;

import java.util.Scanner;

public class stk {
	private int arr[];
	private int SIZE;
	private int top;
	
	stk(int size){
		SIZE =size;
		arr = new int[SIZE];
		top = SIZE;
	}
	
	public void push(int val) {
		if(isFull()) {
			System.out.println("Overfloww");
		}else {
			arr[--top]= val;
		}
	}
	
	public int pop() {
		int temp = -1;
		if(isEmpty()) {
			System.out.println("Underfloww...");
		}else {
			temp = arr[top];
			top++;
		}
		return temp;
	}
	
	public int peek() {
		int temp=-1;
		if(isEmpty()) {
			System.out.println("Underflow..");
		}else {
			temp = arr[top];
		}
		return temp;
	}
	
	public boolean isEmpty() {
		return top == SIZE;
	}
	
	public  boolean isFull() {
		return top == 0;
	}
	
	
	 public static void main(String [] args) {
		 stk q = new stk(3);
		 Scanner sc = new Scanner(System.in);
		 int ch;
		 do {
			 System.out.println("0.Exit");
			 System.out.println("1.push");
			 System.out.println("2.pop");
			 System.out.println("3.peek");
			 System.out.print("Enter the Choice : ");
			 ch = sc.nextInt();
			 
			 switch(ch) {
			 case 1:
				 System.out.print("Enter the Value : ");
				 int val = sc.nextInt();
				 q.push(val);
				 break;
				 
			 case 2:
				
				 int ans = q.pop();
				 System.out.println(ans);
				 break;
				 
			 case 3:
				 System.out.println("Peek : "+q.peek());
				 break;
			 }
			 
		 }while(ch != 0);
	 }
}
