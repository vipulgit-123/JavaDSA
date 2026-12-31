package Lt26BitwiseOperator;

public class power {
    public static void main(String[] args) {
        int n =15;
        int count =0;
        while (n!=0){
            if ((n&1)==1){
                // i got the set bit
                count++;
            }
            //right shift to remove the bit
            n=n>>1;
        }
        System.out.println("Set bit count: "+count);
    }
}
