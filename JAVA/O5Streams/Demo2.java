package JAVA.O5Streams;

import java.util.*;
import java.util.stream.Collectors;

public class Demo2 {
    static void main(String[] args) {
        //Terminal Operations

        List<Integer> list = new ArrayList<>(List.of(1,2,21,52,9));

        //forEach
/*        list.stream()
                .map(x->x+1)
                .forEach(System.out::println);*/

        //forEachOrdered -- used for parallel stream.
/*        list.stream()
                .map(x->x+1)
                .forEachOrdered(System.out::println);*/

/*       List<Integer> list1 =  list.stream()
                .map(x->x+1)
                .toList();
//       list1.add(4);  - tolist() gives the immutable list
        System.out.println(list1);*/

/*        Set<Integer> set =  list.stream()
                .map(x->x+1)
                .collect(Collectors.toSet());
        set.add(3);
        System.out.println(set);*/

        /*Optional<Integer> sum = list.stream()
                .reduce((a,b)->a+b);

        System.out.println(sum.get());*/

        /*int sum = list.stream()
                .reduce(0,(a,b)->a+b);
                System.out.println(sum);*/

/*        long num  = list.stream()
                .filter(x->x>10)
                .count();

        System.out.println(num);*/

/*        Optional<Integer> num1  = list.stream()
                .filter(x->x>10)
                .findFirst();

        System.out.println(num1.get());*/

/*        boolean sum = list.stream()
                .filter(x->x>10)
//                .anyMatch(x->x%2==0);
//        .allMatch(x->x%2==0);
        .noneMatch(x->x%2==0);

        System.out.println(sum);*/

        OptionalInt sum =  list.stream()
                .filter(x->x>10)
                .mapToInt(x->x)
//                .sum();
        .max();
        System.out.println(sum.getAsInt());





        

    }
}
