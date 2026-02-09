// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
class samp {
    static int s[];
    static class item{
        int profit;
        int weight;
            item(int profit,int weight){
                this.profit=profit;
                this.weight=weight;
            }
    }
    public static void sort(item iarr[]){
        Arrays.sort(iarr,new Comparator<item>(){
            public int compare(item val1,item val2){
                if(val1.profit<val2.profit){
                    return 1;
                }else{
                    return -1;
                }
            }
        });
        
        for(item i:iarr){
            System.out.println(i.profit);
        }
    }
    public static void main(String[] args) {
      item iarr[] = {
          new item(10,20),
          new item(30,40),
          new item(50,60),
          new item(70,80)
      };
      samp.sort(iarr);

      ArrayList<Integer> arr= new ArrayList<Integer>();
      arr.add(1);
      arr.add(2);
      arr.add(3);
      arr.add(4);
      arr.add(5);

      s=new int[4];

      LinkedHashSet s = new LinkedHashSet();
      s.add(1);
      s.add(2);
      s.add(1);
      s.add(2);
      System.out.println(s.size()++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++);

    
      
    }
}