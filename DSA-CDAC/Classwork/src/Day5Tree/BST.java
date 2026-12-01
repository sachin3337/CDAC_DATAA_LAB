package Day5Tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class BST {
	public static Scanner sc  = new Scanner(System.in);
	// Node class
	static class Node{
		private Node left;
		private Node right;
		private int data;
		
		public Node(int data) {
			this.data = data;
			left = null;
			right = null;
		}
	}
	
	private Node root;
	
	public BST(){
		root = null;
	}
	
	
	
	
	//  Add Method
	public void addNode(int val) {
		Node newnode = new Node(val);
		
		if(root == null) {
			root = newnode;
			return;
		}
		
		Node trav = root;
		while(true) {
			if(val<trav.data) {
				if(trav.left == null) {
					trav.left = newnode;
					break;
				}
				else trav=trav.left;
				
				}
			
			else {
					if(trav.right==null) {
						trav.right = newnode;
						break;
					}else trav=trav.right;
				}
				
			}
		}
	
	
	// Search
	public boolean search() {
		System.out.print("Enter Value to Search : ");
		int val = sc.nextInt();
		Node trav = root;
		while(trav!=null) {
			if(val==trav.data) {
				return true;
			}else if(val<trav.data) {
				trav = trav.left;
			}else trav = trav.right;
		}
		
		return false;
	}
	
	//delete node
	
	public void deleteNode(int val) {
		Node trav = root;
		Node parent = null;
		
		
		// serach the node parent 
		while(trav!=null) {
			if(trav.data==val) {
				break;
			}
			parent = trav;
			if(val<trav.data) {
				trav = trav.left;
			}else trav = trav.right;
		}
		
		if(trav==null) {
			System.out.println("Key Not Found To Delete..");
		}
		
		if(trav.left != null && trav.right!=null) {
			
			// Find predicessor
			parent = trav;
			Node pred = trav.left;
			
			while(pred.right!=null) {
				parent = pred;
				pred=pred.right;
			}
			
			// repece pre value with with trav(Root to delete)
			trav.data = pred.data;
			
			// remove pred
			if(pred == parent.left) {
				parent.left = pred.left;
			}else if(pred==parent.right) {
				parent.right = pred.left;
			}
			
		}
		
		else if(trav.left==null) {
			if(trav==root) {
				root=root.right;
			}else if( trav == parent.left) {
				parent.left = trav.right;
			}else if(trav == parent.right) {
				parent.right = trav.right;
			}
		}
		
		else if(trav.right==null) {
			if(trav==root) {
				root = trav.left;
			}else if(trav == parent.left) {
				parent.left = trav.left;
			}else if(trav == parent.right) {
				parent.right = trav.left;
			}
		}
	}
	
	
	// DFS 
	public void DFS() {
		Stack<Node> st = new Stack<>();
		st.push(root);
		System.out.print("DFS Traversal : ");
		
		while(!st.isEmpty()) {
			Node temp = st.pop();
			System.out.print(temp.data+" ");

			if(temp.right!=null) st.push(temp.right);
			if(temp.left!=null) st.push(temp.left);
		}
	}
	
	
	// BFS
	public void BFS() {
		Queue<Node> q = new LinkedList<Node>();
		q.add(root);
		
		while(!q.isEmpty()) {
			Node temp = q.poll();
			System.out.print(temp.data+" ");

			if(temp.left!=null) q.add(temp.left);
			if(temp.right!=null) q.add(temp.right);
		}
	}
	
	
	
	
	// Display methods
	public void inorder(Node trav) {
		if(trav==null) return;
		inorder(trav.left);
		System.out.print(trav.data+" ");
		inorder(trav.right);
		
	}
	
	public void preorder(Node trav) {
		if(trav==null) return;
		System.out.print(trav.data+" ");
		inorder(trav.left);
		inorder(trav.right);
		
	}
	
	
	public void postorder(Node trav) {
		if(trav==null) return;
		inorder(trav.left);
		inorder(trav.right);
		System.out.print(trav.data+" ");
		
	}
	
	
	// we can not access the private field of class inside the main
	// so we create wrapper methods for displying
	public void inOrder() {
		System.out.print("InOrder : ");
		inorder(root);
	}
	
	public void preOrder() {
		System.out.println();
		System.out.print("PreOrder : ");
		preorder(root);
	}
	
	
	public void postOrder() {
		System.out.println();
		System.out.print("PostOrder : ");
		postorder(root);
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	
	// delete all
	public void deleteAll() {
		root = null;
	}
	
	
	public static void main(String [] args) {
		
		BST tree = new BST();
		int ch;
		do {
			System.out.println("\n1. Add Node");
			System.out.println("2. Display PreOrder");
			System.out.println("3. Display Inorder");
			System.out.println("4. Display Postorder");
			System.out.println("5. search");
			System.out.println("6. Delete Node");
			System.out.println("7. DFS");
			System.out.println("8. BFS");
			System.out.println("9. Delete All");
			System.out.print("Enter choice : ");
			ch = sc.nextInt();
			
			switch(ch) {
			case 1:
				tree.addNode(8);
				tree.addNode(3);
				tree.addNode(10);
				tree.addNode(2);
				tree.addNode(6);
				tree.addNode(15);
				tree.addNode(4);
				tree.addNode(7);
				tree.addNode(14);
				System.out.print("Enter Val : ");
				int val = sc.nextInt();
				tree.addNode(val);
				
				break;
				
			case 2:
				tree.preOrder();
				break;
				
			case 3:
				tree.inOrder();
				break;
				
				
			case 4:
				tree.postOrder();
				break;
				
			case 5:
				System.out.println();
				boolean flag = tree.search();
				
				if(flag) {
					System.out.println("Key Found...");
				}else System.out.println("Key Not Found..");
				break;
			
			case 6:
				System.out.print("Enter Value to Delete : ");
				int val1 = sc.nextInt();
				tree.deleteNode(val1);
				break;
				
			case 7:
				tree.DFS();
				break;
				
				
			case 8:
				tree.BFS();
				break;
				
			case 9:
				tree.deleteAll();
				break;
				
			default : System.out.println("Invalid Choice..");
				
				
			}
		}while(ch!=0);
		
		
		
		
		
		
	}
	
}



















