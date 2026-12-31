package JAVA.O6CollectionFrameWork.Collection;

import java.util.*;

public class MethodsDemo {

    static void main(String[] args) {

        Collection<Integer> collection = new ArrayList<>();
//        Collection<Integer> collection = new LinkedList<>();
//        Collection<Integer> collection = new HashSet<>();
        collection.add(1);
        collection.add(2);
        collection.add(3);
        collection.add(4);

        //size()
        int n = collection.size();
        System.out.println(collection.size());
        System.out.println(collection.isEmpty()); //collection.size() == 0;

//        boolean contains(Object o)  --> 1,2,3  ---> equals()
        System.out.println(collection.contains(3));

//        iterate()  --> Iterator

        //Object[] --> toArray

        Object[] obj = collection.toArray();

        for(Object ob : obj){
            System.out.print(ob+", ");
        }
        System.out.println();

        //@overloaded method
        // T[] toArray(T[] a)
        Integer []  array= collection.toArray(new Integer[0]);
        for (Integer i : array){
            System.out.print(i+", ");
        }
        System.out.println();

        //boolean add(E e)
        boolean b = collection.add(4);
        System.out.println(b);
        for (Integer i : collection){
            System.out.print(i+", ");
        }
        System.out.println();

        //boolean remove(Object obj)
        System.out.println(collection.remove(4));
        for (Integer i : collection){
            System.out.print(i+", ");
        }
        System.out.println();

        //add all
        collection.addAll(List.of(5,6,7,8,9));
        System.out.println(collection);

        //containsAll
        System.out.println(collection.containsAll(List.of(1,2,3,4)));

        //removeALL
        System.out.println(collection.removeAll(List.of(2)));
//        System.out.println(collection.removeAll(collection)); //null;
        System.out.println(collection);

//        collection.retainAll(List.of(1,2));
//        System.out.println(collection.retainAll(collection));

        collection.clear();
        System.out.println(collection);

        //methods in object class --
        // equals() - compare the reference in object  but in collection it compares the value
        //  hashcode()  -  if 2 object is equal using equals then their hashcode will be same but vice versa may not be true.



    }
}
