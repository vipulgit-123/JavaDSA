package Lt14Strings;

//check the String is a palindrome or not

public class Strings5 {

    public static String reverseString(String string){
        String reverse = "";
        for (int i = string.length() -1; i>=0 ; i--) {
            char ch = string.charAt(i);
            reverse = reverse + ch;
        }
        return reverse;
    }

    static boolean isPalindrome(String string){
        String original = string;
        String reverse = reverseString(original);

        for (int i = 0; i <original.length() ; i++) {
            char ch1 = original.charAt(i);
            char ch2 = reverse.charAt(i);
            if (ch1 != ch2){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
    String str = "RACECAR";
    String reversed= reverseString(str);
        System.out.println(str.equals(reversed));
        System.out.println("Palindrome check : "+isPalindrome(str));
    }
}
