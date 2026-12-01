package Day2;

import java.util.Scanner;

public class CircularQ {
	 private final int SIZE;
	 private int front;
	 private int rear;
	 private int[] arr;
	 
	 CircularQ(int size){
		 SIZE= size;
		 front=-1;
		 rear = -1;
		 arr = new int[SIZE];
	 }
	 
	 // add in the queue
	 public void offer(int value) {
		 if(isFull()) {
			 System.out.println("Queue is Full..");
		 }else {
			 rear = (rear + 1)%SIZE;
			 arr[rear] = value;
		 }
	 }
	 
	 // remove from the queue
	 public int poll() {
		 int temp = -1;
		 if(isEmpty()) {
			 System.out.println("Queue is empty...");
		 }else {
			 temp = arr[(front + 1)%SIZE];
			 front = (front + 1)%SIZE;
			 
			 if(front==rear) front=rear=-1;
		 }
		 return temp;
	 }
	 
	 //peek Elements
	 
	 public int peek() {
		 int temp = -1;
			if(isEmpty())
				System.out.println("Queue is empty");
			else {
				//1. read value from front end
				temp = arr[(front + 1)%SIZE];
			}
			return temp;
	 }
	 
	 // isEmpty()
	 
	 public boolean isEmpty() {
		 return front == rear && rear == -1 ;
	 }
	 
	 // isFull()
	 public boolean isFull() {
		 return (front == -1 && rear == SIZE-1) || (front==rear && rear != -1);
	 }
	 
	 public static void main(String [] args) {
		 CircularQ q = new CircularQ(3);
		 Scanner sc = new Scanner(System.in);
		 int ch;
		 do {
			 System.out.println("0.Exit");
			 System.out.println("1.Offer");
			 System.out.println("2.Poll");
			 System.out.println("3.peek");
			 System.out.print("Enter the Choice : ");
			 ch = sc.nextInt();
			 
			 switch(ch) {
			 case 1:
				 System.out.print("Enter the Value : ");
				 int val = sc.nextInt();
				 q.offer(val);
				 break;
				 
			 case 2:
				
				 int ans = q.poll();
				 System.out.println(ans);
				 break;
				 
			 case 3:
				 System.out.println("Peek : "+q.peek());
				 break;
			 }
			 
		 }while(ch != 0);
	 }
}










