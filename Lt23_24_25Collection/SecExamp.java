package Lt23_24_25Collection;

import java.util.*;

public class SecExamp {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

         list.add(10);
         list.add(20);
         list.add(30);
         list.add(40);
        System.out.println(list);
        list.add(50);
        System.out.println(list);

        list.remove(3);
        System.out.println(list);

        LinkedList<Integer> list2  = new LinkedList<>();
        list2.add(101);
        list2.add(102);
        list.addAll(list2);
        System.out.println(list2);
        System.out.println(list);

        list.removeAll(list2);
        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list2.size());

        list.clear();
        System.out.println(list.size());
        System.out.println(list2);

        Iterator<Integer> iterator = list2.iterator();

        while(iterator.hasNext()){
            System.out.println("Element: "+iterator.next());
        }


        LinkedList<Integer> list3  = new LinkedList<>();
        list3.add(11);
        list3.add(22);
        list3.add(33);
        list3.add(44);
        list3.add(55);

        System.out.println(list3.get(4));
        System.out.println(list3);
        System.out.println(list3.set(3,99));
        System.out.println(list3);

        System.out.println(list3.contains(77));

        //toArray;

        Object[] arr = list3.toArray();
        for (Object obj : arr ) {
            System.out.println(obj);
        }

        LinkedList<Integer> collection = new LinkedList<>();
        collection.add(14);
        collection.add(34);
        collection.add(24);
        collection.add(04);
        collection.add(54);
        collection.add(44);

        Collections.sort(collection);
        System.out.println(collection);

        LinkedList<Integer> newCollection = (LinkedList<Integer>) collection.clone();
        System.out.println(newCollection);

        System.out.println(newCollection.isEmpty());// -- returns false


        LinkedList<Integer> newList = new LinkedList<>();
//        newList.ensureCapacity(100);

        System.out.println(newCollection.indexOf(34));
    }
}
