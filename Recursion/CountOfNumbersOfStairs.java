
import java.util.Scanner;
public class CountOfNumbersOfStairs {

    public static int stairsCount(int n){
      if(n<=1){
        return n;
      }
      int ans = stairsCount(n-1) + stairsCount(n-2);
      return ans;
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the stairs number :");
        n=sc.nextInt();
        int result = stairsCount(n+1);
        System.out.println("Ans -->"+result);

    }
}
