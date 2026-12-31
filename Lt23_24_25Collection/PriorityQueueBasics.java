package Lt23_24_25Collection;


import java.util.Queue;
import java.util.PriorityQueue;


public class PriorityQueueBasics {

    public static void main(String[] args) {

        Queue<Integer> pQ = new PriorityQueue<>();

        //default behaviour -> Integer -> less value -> high priority -> min heap.
        //maxheap  -> Integer -> high value -> high priority

        pQ.offer(12);
        pQ.offer(52);
        pQ.offer(36);
        pQ.offer(2);
        pQ.offer(93);

        System.out.println(pQ);
        System.out.println(pQ.poll());
        System.out.println(pQ);
        System.out.println(pQ.poll());
        System.out.println(pQ);
        System.out.println(pQ.poll());
    }
}
