package JAVA.O6CollectionFrameWork.List;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class MethodDemo {
    static void main(String[] args) {

/*        List<Integer> list = new ArrayList<>();
       list.add(5);
       list.add(8);
       list.add(2);
       list.add(3);

        System.out.println(list);

        System.out.println(list.get(2));

        list.addAll(2,List.of(10,11,12));
        System.out.println(list);
        System.out.println(list.indexOf(2));
        list.remove(3);
        System.out.println(list);

        System.out.println(list.lastIndexOf(5));
        System.out.println(list.indexOf(2));*/

/*        ListIterator<Integer>  listIterator = list.listIterator(    4);

        *//*while(listIterator.hasNext()){
            System.out.print(listIterator.next()+", ");
        }*//*

        while(listIterator.hasPrevious()){
            System.out.print(listIterator.previous()+", ");
        }*/

        // Unmodifiable list

        List<Integer> l = List.of(1,2,3,4,5,6,7,8,9);
        System.out.print(l);
//        System.out.println(l.add(10));
        System.out.println();
        List<Integer> l2 = List.copyOf(l);
        System.out.print(l2);
//        l2.add(10);
    }
}
