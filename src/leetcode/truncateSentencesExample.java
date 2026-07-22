package leetcode;

public class truncateSentencesExample {
    public static void main(String[] args) {
        System.out.println("hi");
        String sentence = "Hello how are you Contestant";
        int k = 4;
        String output = truncateSentences(sentence, k);
        System.out.println("Original Sentence : " + sentence);
        System.out.println("Truncated Sentence: " + output);
    }
    public static  String truncateSentences(String s,int k){
       String [] words = s.split(" ");
       StringBuilder result = new StringBuilder();
       for(int i=0; i<k; i++){
           result.append(words[i]);
           if(i<k-1){
               result.append(" ");
           }

       }
        return result.toString();
    }
}
