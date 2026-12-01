package Day6;

public class BST {
	static class Node{
		private Node left;
		private Node right;
		private int  val;
		
		public Node(int val) {
			this.val = val;
			left = null;
			right = null;
		}
	}
	
	private Node root;
	public BST() {
		root = null;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	public void add(int val) {
		Node newnode = new Node(val);
		if(root == null) {
			root = newnode;
		}else{
			Node trav=root;
			while(true) {
				if(val<trav.val) {
					if(trav.left==null) {
						trav.left = newnode;
						break;
					}else {
						trav = trav.left;
					}
				}else {
					if(trav.right==null) {
						trav.right = newnode;
						break;
					}else {
						trav = trav.right;
					}
				}
			}
		}
	}
	
	
	public void delete(int val) {
		if(root==null) return;
		
	}
	public void inorder(Node root) {
		if(root == null) return;
		
		System.out.print(root.val+" ");
		inorder(root.left);
		inorder(root.right);
	}
	
	
	public void inorderDisplay() {
		inorder(root);
	}
	
	
	public static void main(String [] args) {
		BST tree = new BST();
		tree.add(10);
		tree.add(11);
		tree.add(8);
		tree.add(20);
		tree.add(45);
		tree.add(5);
		
		tree.inorderDisplay();
	}
	
	
	
}
