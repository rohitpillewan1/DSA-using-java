package NumberSuystem;
import java.util.*;

public class BinaryToDecimal {
    public static int decimalNumber(int n){
       int ans=0;
       while(n!=0){
        int d=n%2;
        ans=ans*10+d;
        n=n/2;
       }
       return ans;
    }
    public static void main(String[] args) {
        int n=20;
        int ans=decimalNumber(n);
        System.out.println(ans);
        System.out.println(7  & (1<<2));
        //45,77,89,90,94,99,100
        //0  1  2   3  4  5  6
    }
}
