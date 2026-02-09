public class ReverseNumber {
    public static void main(String[] args) {
        int num=321;
        int d=0;
        int w=0;
        while(num!=0){
            d=num%10;
            w=d+w*10;
            num=num/10;
        }
        System.out.println(w);
    }
}
