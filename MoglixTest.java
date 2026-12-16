package Moglix;
import java.util.*;
public class MoglixTest {
    public static int longestValid(String str){
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int max=0;

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)=='('){
                st.push(i);
            }
            else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                }
                else{
                    int len=i-st.peek();
                     max=Math.max(max,len);
                }
            }
         }
         return max;
    }
    public static void main(String[] args) {
        String str="())";
        int result = longestValid(str);
        System.out.println("Longest Valid Parentheses Length:"+result);
    }
    
}
