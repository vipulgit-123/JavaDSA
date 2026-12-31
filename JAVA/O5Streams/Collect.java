package JAVA.O5Streams;

import java.util.*;
import java.util.stream.Collectors;

public class Collect {
    static void main(String[] args) {

        /*List<Integer> list = new ArrayList<>(List.of(1,13,14,9,11));
        Set<Integer> list2 =  list.stream()
                .map(x->x+1)
                    .collect(Collectors.toSet());

            System.out.println(list2);*/

/*        List<String> list2 = new ArrayList<>(List.of("AA","BBB","CCC"));

        Map<Integer,String> map= list2.stream()
                .map(x->x+1)
                .collect(Collectors.toMap(
                        x->x.length(),
                        x->x
                ));*/

/*        List<Integer> list3 = new ArrayList<>(List.of(1,3,57,24,88,64,22));
        Map<Boolean,List<Integer>> map1 = list3.stream()
                .collect(Collectors.partitioningBy(x->x%2==0));
        System.out.println(map1);*/

        List<String> list4 = new ArrayList<>(List.of("AA","BBB","CCC","DD","EEE"));
        Map<Integer,List<String>> map2 = list4.stream()
                .collect(Collectors.groupingBy(
                        x->x.length(),
                        Collectors.mapping(x->x.toLowerCase(),Collectors.toList())
                ));

        System.out.println(map2);

        String result = list4.stream()
                .collect(Collectors.joining("-"));

//        String result = String.join("-", list4);
        System.out.println(result);
    }
}
