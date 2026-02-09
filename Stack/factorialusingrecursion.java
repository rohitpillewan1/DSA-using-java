public class factorialusingrecursion{
    int fact(int n){
        if(n<=0){
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        factorialusingrecursion f = new factorialusingrecursion();
       int ans=f.fact(5); 
       System.out.println(ans);
    }
}