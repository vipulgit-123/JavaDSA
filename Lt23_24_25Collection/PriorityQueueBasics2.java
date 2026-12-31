package Lt23_24_25Collection;


import java.util.PriorityQueue;
import java.util.Queue;


public class PriorityQueueBasics2 {

    public static void main(String[] args) {

        Queue<Integer> pQ = new PriorityQueue<>((a,b)->b-a);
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
