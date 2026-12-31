package Lt14Strings;

//Count length of String without length()

public class Strings2 {
    public static void main(String[] args) {
        String str = "Vipul";
        int count =0;
        char[] arr = str.toCharArray();
        for (char ch : arr) {
           count++;
        }
        System.out.println(count);

    }
}
