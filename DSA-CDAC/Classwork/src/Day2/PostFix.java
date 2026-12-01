package Day2;

public class PostFix {
	public static int calculateExpression(int op1, char ele, int op2) {
		switch(ele) {
		case '+': return op1 + op2;
		case '*': return op1 * op2;
		case '/': return op1 / op2;
		case '-': return op1 - op2;
		case '%': return op1 % op2;
		case '$': return (int)Math.pow(op1, op2);
		}	
		return 0;
	}
	public static int postFixEvalution(String str) {
		int [] arr = new int[10];
		int top=-1;
		
		for(int i=0; i<str.length(); i++) {
			char ele = str.charAt(i);
			
			if(Character.isDigit(ele)) {
				arr[++top] = ele - '0';
			}else {
				int op2 = arr[top--];
				int op1 = arr[top--];
				 int ans = calculateExpression(op1, ele , op2);
				 arr[++top]=ans;
			}
		}
		return arr[top];
	}
	
	public static void main(String [] arr) {
		String str = "456*3/+9+7-";
		System.out.println("Expression : "+str);
		
		int ans = postFixEvalution(str);
		System.out.println("Ans : "+ans);
	}
}
