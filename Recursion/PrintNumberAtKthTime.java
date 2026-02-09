public class PrintNumberAtKthTime {

    public static void printNumber(int n,int k){
        if(k==1){
            System.out.println(n);
            return ;
        }
        printNumber(n,k-1);
        System.out.println(n*k);
    }
   public static void main(String[] args) {
        int n=4;
        int k=5;
        printNumber(n,k);
   }
}
