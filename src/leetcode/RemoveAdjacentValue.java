package leetcode;

public class RemoveAdjacentValue {


        public static String removeDuplicates(String s) {

            StringBuilder result = new StringBuilder();

            for (char ch : s.toCharArray()) {

                if (result.length() > 0 &&
                        result.charAt(result.length() - 1) == ch) {

                    result.deleteCharAt(result.length() - 1);

                } else {
                    result.append(ch);
                }
            }

            return result.toString();
        }

    public static void main(String[] args) {

        String s = "abbaca";
        String result = removeDuplicates(s);
        System.out.println("Result after removing adjacent duplicates: " + result);
    }
    }

