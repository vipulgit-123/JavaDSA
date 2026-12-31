package JAVA.O5Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Demo {

    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(5,13,19,20,45));

/*        Stream<Integer> stream = list.stream();
        stream = stream.filter(x->x>10);
        stream = stream.map(x->x*2);
        stream.forEach(System.out:: println);*/

        list.stream()
                .filter(x->x>10)
                .filter(x->x%2==0)
                .map(x->x*2)
                .forEach(System.out::println);


        List<List<Integer>> list2 = List.of(
                List.of(1,2),
                List.of(3,4)
        );

        list2.stream()
                .flatMap(x->x.stream())
                .map(x->x*2)
                .forEach(System.out::println);

        List<Integer> list3 = new ArrayList<>(List.of(11,34,22,13,34,1,13,44));

        list3.stream()
                .filter(x->x>10)
                .sorted((a,b)->b-a)
                .map(x->x*2)
                .distinct()
                .forEach(System.out::println);


        Stream.iterate(1,x->x+1)
                .limit(20)
                .skip(5)
                .forEach(System.out::println);



    }
}
