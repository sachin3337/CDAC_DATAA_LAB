package Day2;

import java.util.Stack;

public class InfixToPostFix {
	
	public static int priorityElement(char ele) {
		switch(ele) {
		case '$':return 10;
		case '*':return 9;
		case '/':return 9;
		case '%':return 9;
		case '+':return 8;
		case '-':return 8;
		
		}
		return 0;
	}
	
	public static String infixToPostfix(String str) {
		Stack<Character> st = new Stack<>();
		StringBuffer sb = new StringBuffer();
		
		for(int i = 0; i<str.length(); i++) {
			char ele = str.charAt(i);
			if(Character.isDigit(ele)) sb.append(ele);
			else if(ele=='(') {
				st.add(ele);
			}else if(ele == ')') {
				while(st.peek() != '(') {
					sb.append(st.pop());
				}st.pop();
			}else {
				while(!st.isEmpty() &&  priorityElement(st.peek())>= priorityElement(ele)) {
					sb.append(st.pop());
				}
				st.push(ele);
			}
			
		}
		while(!st.isEmpty()) {
			sb.append(st.pop());
		}
		return sb.toString();
	}
	public static void main(String [] args) {
		String str = "5+9-4*(8-6/2)+1$(7-3)";
		System.out.println(str);
		String ans = infixToPostfix(str);
		System.out.println(ans);
	}
}
