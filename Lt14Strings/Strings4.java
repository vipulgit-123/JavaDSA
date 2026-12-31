package Lt14Strings;

//Reverse a String

public class Strings4 {

    public static String reverseString(String str){
        String reverse = "";
        int n = str.length();
        for (int i =n-1; i>=0; i--) {
            char ch  =str.charAt(i);
            reverse = reverse + ch;
        }
        return reverse;
    }

    public static void main(String[] args) {
        String str ="Vipul";
        System.out.println(reverseString(str));
        for (int i = str.length()-1; i>=0; i--) {
            System.out.print(str.charAt(i));
        }
    }
}
