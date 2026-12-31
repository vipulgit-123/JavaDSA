package Lt12Methods;

public class Example1 {
    static void printTable(){
        for (int i = 1; i <=10 ; i++) {
                int ans = 2*i;
            System.out.println("2*"+i+"-> "+ans );
        }
    }

    static int add(int x, int y){
        return x+y;
    }

    static void sum(int a, int b){ // data which we receives it called as parameters
        int c = a+b;
        System.out.println(a+"+"+b+" = "+c);
    }

     public static void main(String[] args) {
        System.out.println("Hi it is a Table");
        printTable();
        sum(2,3);// the data here we send called arguments
        sum(8,7);// the data here we send called arguments
        int result = add(2,2);
         System.out.println(result);
         System.out.println("BYE...!");
    }
}
