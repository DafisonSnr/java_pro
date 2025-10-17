public class Solution {
    public static <Char> void main(String[] args) {
        String str1 = "Hello I am learning Java";
       String[] str = str1.split(" ");

        for (String word: str) {
           StringBuilder newStr = new StringBuilder(word);
            System.out.println(newStr.reverse());
        }


    }
}
