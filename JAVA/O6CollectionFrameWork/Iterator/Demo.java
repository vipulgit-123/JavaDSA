package JAVA.O6CollectionFrameWork.Iterator;

import java.util.*;

public class Demo {

    static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);

        Collection<Integer> collection = new HashSet<>();
        collection.add(10);
        collection.add(20);
        collection.add(30);
        collection.add(40);
        collection.add(50);
        collection.add(60);

        Iterator<Integer> iterator = list.iterator();
        Iterator<Integer> iterator1 = collection.iterator();

        /*while (iterator.hasNext()){
            System.out.print(iterator.next()+", ");
        }*/

        while (iterator1.hasNext()){
            System.out.println(iterator1.next()+", ");
        }


    }
}
