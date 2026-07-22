package leetcode;

public class MergeStringAlternatively {
    public static void main(String[] args) {

        String s1="SHIV";
        String s2="@#@#@#@#@#@#";
        String mergedsen =mergedAlternatively(s1,s2);
        System.out.println("merged string is: " + mergedsen);

    }
public static String mergedAlternatively(String s1, String s2){
        StringBuilder result= new StringBuilder();
        int i=0;
        int j=0;
        while(i<s1.length() && j<s2.length()){
            result.append(s1.charAt(i));
            result.append(s2.charAt(j));
            i++;
            j++;
        }
        while(i<s1.length()){
            result.append(s1.charAt(i));
            i++;
        }

    while(j<s2.length()){
        result.append(s2.charAt(j));
        j++;
    }

        return result.toString();
}

}
