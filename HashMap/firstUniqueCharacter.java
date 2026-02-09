import java.util.*;
public class firstUniqueCharacter {
   public static void main(String[] args) {
     String s="loveleetcode";
     Stack<Character> c = new Stack<Character>();
     
     LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
     for(int i=0;i<s.length();i++)
     {
        if(map.containsKey(s.charAt(i))){
            map.put(s.charAt(i),map.get(s.charAt(i))+1);
        }else{
            map.put(s.charAt(i),1);
        }
        
     }
     System.out.println(map);
     int result = -1;
     for(int i=0;i<map.size();i++){
       if(map.get(s.charAt(i))==1){
         result = i;
         break;
       }
     }
    

     System.out.println(result);
          
   } 
}
