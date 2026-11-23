package leetcode;

import java.util.HashMap;
import java.util.Map;

public class ShuffleStringExample2 {

    public static  String  restoreString(String s, int [] indices  ){
        Map<Integer, Character> map= new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(indices[i], s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            sb.append(map.get(i));

        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String s="codeleet";
        int [] indices={4,5,6,7,0,2,1,3};
        String output=restoreString(s,indices);
        System.out.println("Original String: " + s);
        System.out.println("Restored String: " + output);
    }
}


