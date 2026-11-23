package leetcode;

public class ShuffleStringExample {

    public static  String restoreString(String s, int [] indices){

        StringBuilder result= new StringBuilder();
        for(int i=0; i<s.length(); i++){
            result.append(" ");
        }
        for(int i=0; i<s.length(); i++){
            result.setCharAt(indices[i], s.charAt(i));

        }
        return result.toString();
    }

    public static void main(String[] args) {

        String s="codeleet";
        int [] indices={4,5,6,7,0,2,1,3};
        String output=restoreString(s,indices);
        System.out.println("Original string: "+s);
        System.out.println("Restored string: "+output);
    }
}

