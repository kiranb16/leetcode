package leetcode;

public class BalancedString {
    public static void main(String[] args) {
        String s="RLRRLLRLRL";
        balancedStringSplit( s);
        int result = balancedStringSplit(s);
        System.out.println("Balanced Strings: " + result);
    }

    private static int balancedStringSplit(String s) {
        int count= 0;
        int balance=0;
        for(int i=0; i<s.length();i++){
            if(s.charAt(i)=='R'){
                balance++;
            }else{
                balance--;
            }
            if(balance==0){
                count++;

            }
        }

        return count;
    }

}

