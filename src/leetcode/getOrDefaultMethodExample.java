package leetcode;

import java.util.Arrays;
import java.util.Map;

public class getOrDefaultMethodExample {

    public static void main(String[] args) {
      // count of character in a string using getOrDefault method
        String s="hello world";
        char[] words=s.toCharArray();
        Map<Character,Integer> map= new java.util.HashMap<>();

        for(char c: words){
            map.put(c, map.getOrDefault(c,0)+1);
        }
        System.out.println(map);

        System.out.println("normal method to get map");
        Map<Character,Integer> map2= new java.util.HashMap<>();
        for(char ch: words){
            if(map2.containsKey(ch)){
                map2.put(ch, map2.get(ch)+1);
            }else{
                map2.put(ch,1);
            }
        }
        System.out.println(map2);
    }
}
