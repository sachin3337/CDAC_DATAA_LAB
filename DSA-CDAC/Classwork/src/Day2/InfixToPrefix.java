package Day2;

import java.util.Stack;

public class InfixToPrefix {
	public static int priorityCheck(char ele) {
		switch(ele) {
		case '$': return 10;
		case '*': return 9;
		case '/': return 9;
		case '%': return 9;
		case '-': return 8;
		case '+': return 8;
		}
		return 0;
	}
	
	public static String infixToPrefix(String str) {
		Stack<Character> st = new Stack<>();
		StringBuffer prefix = new StringBuffer();
		
		for(int i = str.length()-1; i>=0; i--) {
			char ele = str.charAt(i);
			
			if(Character.isDigit(ele)) {
				prefix.append(ele);
			}else if(ele == ')') st.push(ele);
			
			else if(ele == '(') {
				while(st.peek()!=')') {
					prefix.append(st.pop());
				}
				st.pop();
			}
			else {
				while(!st.isEmpty() && priorityCheck(st.peek())>priorityCheck(ele)) {
					prefix.append(st.pop());
				}
				st.push(ele);
			}
		}
		while(!st.isEmpty()) {
			prefix.append(st.pop());
		}
		
		return prefix.reverse().toString();
	}
	
	
	public static void main(String [] args) {
		String str = "5+9-4*(8-6/2)+1$(7-3)";
		System.out.println(str);
		String ans = infixToPrefix(str);
		System.out.println(ans);
	}
	
}
