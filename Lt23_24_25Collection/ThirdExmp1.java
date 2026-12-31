package Lt23_24_25Collection;

import java.util.ArrayDeque;
import java.util.Deque;

public class ThirdExmp1 {


    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(22);
        stack.push(4);
        stack.push(90);

        System.out.println(stack);

        stack.pop();
        System.out.println(stack);

    }
}
