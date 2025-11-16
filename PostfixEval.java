import java.util.*;
class PostfixEval {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();
        String arr[] = exp.split(" ");

        Stack<Integer> st=new Stack<>();

        for(String s : arr){
            if(Character.isDigit(s.charAt(0)))
                st.push(Integer.parseInt(s));
            else {
                int b=st.pop();
                int a=st.pop();
                switch(s){
                    case "+": st.push(a+b); break;
                    case "-": st.push(a-b); break;
                    case "*": st.push(a*b); break;
                    case "/": st.push(a/b); break;
                }
            }
        }

        System.out.println(st.pop());
    }
}
