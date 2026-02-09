abstract class Abstraction{
    public int age;
    public abstract void setData(int age);
    public abstract void disData();
}

public class samp extends Abstraction  {
  public  void setData(int age){
        this.age = age;
        System.out.println(age);
    }
    public void disData(){
            System.out.println(age);
    }
    public static void main(String[] args) {
       Abstraction b = new samp();
       b.setData(12);
       b.disData();
    }
}
