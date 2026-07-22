package leetcode;

public class SecondLargestDigit {
    public static void main(String[] args) {
        String s="Kiran4335";
        int secondedLargest =secondLargest(s);
        System.out.println("Second largest digit in the string is: " + secondedLargest);
    }
    public static int secondLargest(String s){
        int largest=-1;
        int secondLargest= -1;
        for (char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int digit= c -'0';    // This converts a digit character like '5' into the integer 5.
                if(digit > largest){
                    secondLargest= largest;
                     largest= digit;
                }else if( digit < largest  && digit >secondLargest){
                    secondLargest= digit;
                }
            }
        }
        return secondLargest;
    }
}
