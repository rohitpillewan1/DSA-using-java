import java.util.Stack;

public class DDIIFANG {

    public static void generateNumber(String str){
        Stack<Integer> stack = new Stack<Integer>();
        for(int i=0;i<=str.length();i++){
            stack.push(i+1);
            if(i==str.length() || str.charAt(i)=='I'){
                while(!stack.empty()){
                    System.out.print(""+stack.pop());
                }
            }
        }
    }
    public static void main(String[] args) {
        String str ="DDDII";
        generateNumber(str);
    }
}
